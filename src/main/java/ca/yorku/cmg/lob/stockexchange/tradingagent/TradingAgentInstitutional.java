package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * A TradingAgent representing an institutional trader (e.g., a bank or fund).
 * Delegates trading behaviour to the assigned {@link ITradingStrategy}.
 */
public class TradingAgentInstitutional extends TradingAgent {

    public TradingAgentInstitutional(Trader t, StockExchange e, NewsBoard n, ITradingStrategy strategy) {
        super(t, e, n, strategy);
    }
}
