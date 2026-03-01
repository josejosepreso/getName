import static java.util.Optional.ofNullable;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.function.Function;

void main() {
	final Function<Character[], String> filterA = arr -> Arrays.stream(arr).filter(c -> c == 'A').toString();

	final String message = ofNullable("Hello, world")
		.map(String::toUpperCase)
		.map(String::toCharArray)
		.map(filterA)
		.orElse(null);

	System.out.println("Hello, world!");
}
