package lotto.validation;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {

    private Validator() {
    }

    private static final String ERROR_PREFIX = "[ERROR] ";

    public static void validatePurchaseAmount(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액을 입력해야 합니다.");
        }
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 숫자여야 합니다.");
        }

        int amount = Integer.parseInt(input);
        if (amount <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 0보다 커야 합니다.");
        }
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public static void validateWinningNumbers(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException(ERROR_PREFIX + "당첨 번호를 입력해야 합니다.");
        }
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 6개여야 합니다.");
        }

        validateRange(numbers);
        validateDuplicates(numbers);
    }

    public static void validateBonusNumber(int bonus, List<Integer> winningNumbers) {
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validateDuplicates(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != numbers.size()) {
            throw new IllegalArgumentException(ERROR_PREFIX + "중복된 번호가 존재합니다.");
        }
    }
}
