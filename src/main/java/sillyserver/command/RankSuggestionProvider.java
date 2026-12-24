package sillyserver.command;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;
import sillyserver.Sillyserver;

public class RankSuggestionProvider {
    public static final SuggestionProvider<CommandSourceStack> RANKS = SuggestionProviders.serverOnly((server, ctx, builder) ->
            SuggestionContext.suggest(Sillyserver.RANKS.keySet().stream(), builder));
    
    private RankSuggestionProvider() {}
}
