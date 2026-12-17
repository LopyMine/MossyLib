package net.lopymine.mossylib.utils.command;

import com.mojang.brigadier.suggestion.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.*;

//? if >=26.4 {
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.suggestions.*;
//?} else {
/*import net.minecraft.commands.SharedSuggestionProvider;
*///?}

@SuppressWarnings("unused")
public class ClientCommandSuggestions {

	public static <S> SuggestionProvider<S> of(Supplier<? extends Iterable<String>> values) {
		//? if >=26.4 {
		return custom((builder) -> SuggestionContext.suggest(values.get(), builder));
		//?} else {
		/*return custom((builder) -> SharedSuggestionProvider.suggest(values.get(), builder));
		*///?}
	}

	public static <S> SuggestionProvider<S> custom(Function<SuggestionsBuilder, CompletableFuture<Suggestions>> function) {
		//? if >=26.4 {
		return new ClientSuggestion(function).toBrigadier();
		//?} else {
		/*return (context, builder) -> function.apply(builder);
		*///?}
	}

	//? if >=26.4 {
	private record ClientSuggestion(Function<SuggestionsBuilder, CompletableFuture<Suggestions>> function) implements SerializableCustomSuggestion {

		@Override
		public SerializableCustomSuggestion.Type<ClientSuggestion> type() {
			return SerializableCustomSuggestion.singletonType(this);
		}

		@Override
		public CompletableFuture<Suggestions> generate(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) {
			return this.function.apply(builder);
		}
	}
	//?}
}
