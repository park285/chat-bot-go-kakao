package com.kakao.talk.core.net.okhttp.exception;

import com.kakao.talk.core.net.okhttp.model.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: TalkStatusException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/core/net/okhttp/exception/TalkStatusException;", "Lcom/kakao/talk/core/net/okhttp/exception/TalkServiceException;", "Lcom/kakao/talk/core/net/okhttp/model/Status;", "status", "", "body", "<init>", "(Lcom/kakao/talk/core/net/okhttp/model/Status;Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "d", "e", "C", "Lcom/kakao/talk/core/net/okhttp/model/Status;", "g", "()Lcom/kakao/talk/core/net/okhttp/model/Status;", "D", "Ljava/lang/String;", "f", "Lorg/json/JSONObject;", "E", "Lorg/json/JSONObject;", "jsonObject", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TalkStatusException extends TalkServiceException {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Status status;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final String body;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final JSONObject jsonObject;

    public TalkStatusException(Status status, String str) {
        JSONObject jSONObject;
        Intrinsics.j(status, "status");
        this.status = status;
        this.body = str;
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = null;
        }
        this.jsonObject = jSONObject;
    }

    public final String c() {
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject != null) {
            return jSONObject.optString("message");
        }
        return null;
    }

    public final String d() {
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject != null) {
            return jSONObject.optString("errUrl");
        }
        return null;
    }

    public final String e() {
        JSONObject jSONObject = this.jsonObject;
        if (jSONObject != null) {
            return jSONObject.optString("errUrlLabel");
        }
        return null;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }
}
