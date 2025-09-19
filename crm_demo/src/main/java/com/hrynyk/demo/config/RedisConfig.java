package com.hrynyk.demo.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.serializer.support.DeserializingConverter;
import org.springframework.core.serializer.support.SerializingConverter;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.io.Serializable;

@Configuration
class RedisConfig {

    @Bean
    RedisConnectionFactory connectionFactory(@Value("${spring.redis.host:localhost}") String host,
                                             @Value("${spring.redis.port:6379}") int port) {
        return new LettuceConnectionFactory(new RedisStandaloneConfiguration(host, port));
    }


    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
        final RedisTemplate<String, Object> template = new RedisTemplate<String, Object>();
        template.setConnectionFactory(redisConnectionFactory);
        template.setDefaultSerializer(new GenericJackson2JsonRedisSerializer());
        template.setKeySerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new GenericJackson2JsonRedisSerializer());
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        return template;
    }


    public static class CustomResponseEntitySerializer implements Serializable {
        private Object object;
        private MediaType mediaType;
        static final long serialVersionUID = 42L;

        private CustomResponseEntitySerializer(Object object, MediaType mediaType) {
            this.object = object;
            this.mediaType = mediaType;
        }

        public Object getObject() {
            return object;
        }

        public void setObject(Object object) {
            this.object = object;
        }

        public MediaType getMediaType() {
            return mediaType;
        }

        public void setMediaType(MediaType mediaType) {
            this.mediaType = mediaType;
        }
    }


    public static class CustomRedisSerializer implements RedisSerializer<Object> {

        private Converter<Object, byte[]> serializer = new SerializingConverter();
        private Converter<byte[], Object> deserializer = new DeserializingConverter();

        static final byte[] EMPTY_ARRAY = new byte[0];

        public Object deserialize(byte[] bytes) {
            if (isEmpty(bytes)) {
                return null;
            }

            try {
                Object object = deserializer.convert(bytes);
                if (object instanceof CustomResponseEntitySerializer) {
                    CustomResponseEntitySerializer customResponseEntitySerializer = (CustomResponseEntitySerializer) object;
                    return ResponseEntity.status(HttpStatus.OK).contentType(customResponseEntitySerializer.mediaType).body(customResponseEntitySerializer.object);
                }
                return object;
            } catch (Exception ex) {
                throw new SerializationException("Cannot deserialize", ex);
            }
        }

        public byte[] serialize(Object object) {
            if (object == null) {
                return EMPTY_ARRAY;
            }

            if (object instanceof ResponseEntity) {
                ResponseEntity responseEntity = (ResponseEntity) object;
                if (responseEntity.getStatusCode() == HttpStatus.OK) {
                    CustomResponseEntitySerializer customResponseEntitySerializer =
                            new CustomResponseEntitySerializer(responseEntity.getBody(), responseEntity.getHeaders().getContentType());

                    try {
                        return serializer.convert(customResponseEntitySerializer);
                    } catch (Exception ex) {
                        return EMPTY_ARRAY;

                    }
                } else {
                    return EMPTY_ARRAY;
                }

            }

            try {
                return serializer.convert(object);
            } catch (Exception ex) {
                return EMPTY_ARRAY;

            }
        }

        private boolean isEmpty(byte[] data) {
            return (data == null || data.length == 0);
        }
    }



}