/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.config;

import com.iflytek.utp.listener.RedisChannelListener;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.redis.RedisProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;

@Configuration
public class RedissonConfig {
    @Autowired
    private RedisProperties redisProperties;

    @Bean
    public RedissonClient getRedisson() {
        Config config = new Config();
        String redisUrl = String.format("redis://%s:%s", this.redisProperties.getHost() + "", this.redisProperties.getPort() + "");
        config.useSingleServer().setAddress(redisUrl).setPassword(this.redisProperties.getPassword());
        config.useSingleServer().setDatabase(this.redisProperties.getDatabase());
        config.useSingleServer().setConnectionMinimumIdleSize(5);
        return Redisson.create(config);
    }

    @Bean
    public RedisMessageListenerContainer container(RedisConnectionFactory connectionFactory) {
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        container.addMessageListener((MessageListener)this.consumerRedis(), this.topic());
        return container;
    }

    @Bean
    public ChannelTopic topic() {
        return new ChannelTopic("CoreCmdList");
    }

    @Bean
    public RedisChannelListener consumerRedis() {
        return new RedisChannelListener();
    }
}

