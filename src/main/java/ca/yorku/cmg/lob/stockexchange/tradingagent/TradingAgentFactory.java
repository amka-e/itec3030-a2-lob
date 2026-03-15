package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * Concrete implementation of {@link AbstractTradingAgentFactory}.
 * Creates {@link TradingAgentInstitutional} or {@link TradingAgentRetail} objects,
 * each configured with a {@link TradingStrategyConservative} or {@link TradingStrategyAggressive}.
 */
public class TradingAgentFactory extends AbstractTradingAgentFactory {

    @Override
    public TradingAgent createAgent(String type, String style, Trader t, StockExchange e, NewsBoard n) {
        ITradingStrategy strategy;
        if ("Aggressive".equalsIgnoreCase(style)) {
            strategy = new TradingStrategyAggressive();
        } else {
            strategy = new TradingStrategyConservative();
        }

        if ("Institutional".equalsIgnoreCase(type)) {
            return new TradingAgentInstitutional(t, e, n, strategy);
        } else {
            return new TradingAgentRetail(t, e, n, strategy);
        }
    }
}
