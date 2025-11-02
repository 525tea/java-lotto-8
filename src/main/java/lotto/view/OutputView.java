package lotto.view;

import lotto.domain.service.LottoResult;
import lotto.domain.draw.Rank;
import lotto.domain.ticket.Lottos;

import java.util.Comparator;

public class OutputView {

    public void printPurchasedLottos(Lottos lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        lottos.tickets().forEach(lotto -> System.out.println(lotto));
    }

    public void printResult(LottoResult result, int purchaseAmount) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        result.getStatistics().entrySet().stream()
                .filter(entry -> entry.getKey() != Rank.NONE)
                .sorted(Comparator.comparingInt(e -> e.getKey().ordinal()))
                .forEach(entry ->
                        System.out.printf("%s - %d개%n",
                                entry.getKey().getMessage(),
                                entry.getValue()
                        )
                );

        double profitRate = result.calculateProfitRate(purchaseAmount);
        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }

    public void printError(String message) {
        System.out.println("[ERROR] " + message);
    }
}
