package com.androidsamples.sources.utils

import org.json.JSONException
import org.json.JSONObject

object JsonUtils {

    fun parse(json: String): JSONObject? = try {
        JSONObject(json)
    } catch (e: JSONException) {
        null
    }

    fun JSONObject.getStringOrNull(key: String): String? =
        if (has(key) && !isNull(key)) getString(key) else null

    fun toJson(map: Map<String, Any?>): String = JSONObject(map).toString()
}
