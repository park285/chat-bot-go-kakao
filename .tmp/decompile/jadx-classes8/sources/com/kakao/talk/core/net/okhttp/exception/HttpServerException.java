package com.kakao.talk.core.net.okhttp.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: HttpServerException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/kakao/talk/core/net/okhttp/exception/HttpServerException;", "Lcom/kakao/talk/core/net/okhttp/exception/TalkServiceException;", "", "code", "", "body", "<init>", "(ILjava/lang/String;)V", "C", "I", "d", "()I", "D", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lorg/json/JSONObject;", "E", "Lorg/json/JSONObject;", "getJsonObject", "()Lorg/json/JSONObject;", "jsonObject", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpServerException extends TalkServiceException {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final int code;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final String body;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final JSONObject jsonObject;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpServerException(int i, String str) {
        JSONObject jSONObject;
        super(str);
        Intrinsics.j(str, "body");
        this.code = i;
        this.body = str;
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = null;
        }
        this.jsonObject = jSONObject;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getCode() {
        return this.code;
    }
}
