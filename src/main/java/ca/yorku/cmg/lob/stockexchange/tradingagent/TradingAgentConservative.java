package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * @deprecated Use {@link TradingAgentInstitutional} or {@link TradingAgentRetail} with
 * {@link TradingStrategyConservative} via the {@link TradingAgentFactory} instead.
 * Kept for backwards compatibility.
 */
@Deprecated
public class TradingAgentConservative extends TradingAgent {

    public TradingAgentConservative(Trader t, StockExchange e, NewsBoard n) {
        super(t, e, n, new TradingStrategyConservative());
    }
}
