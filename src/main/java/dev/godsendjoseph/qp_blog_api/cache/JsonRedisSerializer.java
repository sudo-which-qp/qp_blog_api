package dev.godsendjoseph.qp_blog_api.cache;

import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import tools.jackson.databind.json.JsonMapper;

public class JsonRedisSerializer<T> implements RedisSerializer<T> {

    private final JsonMapper jsonMapper;
    private final Class<T> type;

    public JsonRedisSerializer(JsonMapper jsonMapper, Class<T> type) {
        this.jsonMapper = jsonMapper;
        this.type = type;
    }

    @Override
    public byte[] serialize(T value) throws SerializationException {
        if (value == null) return new byte[0];
        try {
            return jsonMapper.writeValueAsBytes(value);
        } catch (Exception e) {
            throw new SerializationException("Could not write JSON", e);
        }
    }

    @Override
    public T deserialize(byte[] bytes) throws SerializationException {
        if (bytes == null || bytes.length == 0) return null;
        try {
            return jsonMapper.readValue(bytes, type);
        } catch (Exception e) {
            throw new SerializationException("Could not read JSON", e);
        }
    }
}