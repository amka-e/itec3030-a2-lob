package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.orderbook.Ask;
import ca.yorku.cmg.lob.orderbook.Bid;
import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.BadNews;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.GoodNews;
import ca.yorku.cmg.lob.trader.Trader;
import ca.yorku.cmg.lob.tradestandards.IOrder;

/**
 * Conservative trading strategy: reacts carefully to news with smaller quantities and tighter price moves.
 */
public class TradingStrategyConservative implements ITradingStrategy {

    @Override
    public void actOnEvent(Event e, int pos, int price) {
        throw new UnsupportedOperationException("Use actOnEvent(Event, int, int, Trader, StockExchange)");
    }

    /**
     * React conservatively to a news event by placing a modest order.
     * @param e     The event
     * @param pos   Current position in the security
     * @param price Current price
     * @param t     The trader placing the order
     * @param exc   The stock exchange to submit orders to
     */
    public void actOnEvent(Event e, int pos, int price, Trader t, StockExchange exc) {
        IOrder newOrder = null;
        if (e instanceof GoodNews) {
            newOrder = new Bid(t, e.getSecrity(), (int) Math.round(price * 1.05), (int) Math.round(pos * 0.2), e.getTime());
        } else if (e instanceof BadNews) {
            newOrder = new Ask(t, e.getSecrity(), (int) Math.round(price * 0.95), (int) Math.round(pos * 0.2), e.getTime());
        } else {
            System.out.println("Unknown event type");
        }
        if (newOrder != null) {
            exc.submitOrder(newOrder, e.getTime());
        }
    }
}
