package lotto.view;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class OutputView {

    private static final NumberFormat NUMBER_FORMAT = NumberFormat.getInstance(Locale.KOREA);

    private OutputView() {
    }

    public static void printPurchaseCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }

    public static void printLottos(List<List<Integer>> lottos) {
        for (List<Integer> lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public static void printStatisticsHeader() {
        System.out.println("당첨 통계");
        System.out.println("---");
    }

    public static void printStatistics(Map<String, Integer> statistics) {
        for (Map.Entry<String, Integer> entry : statistics.entrySet()) {
            System.out.printf("%s - %d개%n", entry.getKey(), entry.getValue());
        }
    }

    public static void printProfitRate(double profitRate) {
        System.out.printf("총 수익률은 %.1f%%%n", profitRate);
    }

    public static void printErrorMessage(String message) {
        System.out.println(message);
    }
}
