package dev.tonimatas.discordticketing;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.MemberCachePolicy;
import net.dv8tion.jda.api.utils.cache.CacheFlag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;

public class DiscordBot {
    public static Logger LOGGER = LogManager.getLogger();
    
    public static void init() {
        JDA jda = JDABuilder.createDefault(null)
                .enableIntents(Arrays.stream(GatewayIntent.values()).toList())
                .enableCache(Arrays.stream(CacheFlag.values()).toList())
                .setBulkDeleteSplittingEnabled(false)
                .setMemberCachePolicy(MemberCachePolicy.ALL)
                .setActivity(Activity.playing("Helping people"))
                .setAutoReconnect(true)
                .build();

        try {
            jda.awaitReady();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        
        LOGGER.info("Discord bot started correctly!");
    }
}
