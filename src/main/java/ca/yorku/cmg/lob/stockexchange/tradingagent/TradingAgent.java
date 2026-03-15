package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * An abstract trading agent that receives news and reacts by submitting ask or bid orders.
 * Uses a pluggable {@link ITradingStrategy} to determine reaction behaviour, and implements
 * {@link INewsObserver} to receive push notifications from the {@link NewsBoard}.
 */
public abstract class TradingAgent implements INewsObserver {

    protected Trader t;
    protected StockExchange exc;
    protected NewsBoard news;
    protected ITradingStrategy strategy;

    /**
     * Constructor
     * @param t        The {@link Trader} object associated with the agent.
     * @param e        The {@link StockExchange} object at which the agent trades.
     * @param n        The {@link NewsBoard} object that generates news events.
     * @param strategy The {@link ITradingStrategy} that governs how this agent reacts to events.
     */
    public TradingAgent(Trader t, StockExchange e, NewsBoard n, ITradingStrategy strategy) {
        this.t = t;
        this.exc = e;
        this.news = n;
        this.strategy = strategy;
        // Register for push notifications at construction time (Observer pattern)
        n.subscribe(this);
    }

    /**
     * Method to be called as time advances to {@code time}.
     * In response the TradingAgent will poll the NewsBoard for events (pull model).
     * @param time The time to advance to.
     */
    public void timeAdvancedTo(long time) {
        pollForEvents(time);
    }

    /**
     * Called by the NewsBoard to push an event to this observer (push model).
     * @param e The {@link Event} being pushed.
     */
    @Override
    public void update(Event e) {
        examineEvent(e);
    }

    /**
     * Examine if an event is relevant for the Agent, i.e., if the Agent has a position on it.
     * @param e The {@link Event} object in question
     */
    private void examineEvent(Event e) {
        int positionInSecurity = exc.getAccounts().getTraderAccount(t).getPosition(e.getSecrity().getTicker());
        if (positionInSecurity > 0) {
            actOnEvent(e, positionInSecurity, exc.getPrice(e.getSecrity().getTicker()));
        }
    }

    /**
     * Check into the {@link NewsBoard} if there are any events at time {@code time}.
     * @param time The time for which to poll for events. Unit is days.
     */
    private void pollForEvents(long time) {
        Event e = news.getEventAt(time);
        if (e != null) {
            examineEvent(e);
        }
    }

    /**
     * Act in response to a news {@link Event} using the assigned strategy.
     * @param e     The {@link Event} in question
     * @param pos   The position (number of units) of the trader in the relevant ticker.
     * @param price The current price of the relevant ticker.
     */
    protected void actOnEvent(Event e, int pos, int price) {
        if (strategy instanceof TradingStrategyAggressive) {
            ((TradingStrategyAggressive) strategy).actOnEvent(e, pos, price, t, exc);
        } else if (strategy instanceof TradingStrategyConservative) {
            ((TradingStrategyConservative) strategy).actOnEvent(e, pos, price, t, exc);
        }
    }
}
