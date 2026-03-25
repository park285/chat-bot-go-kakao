package com.kakao.talk.drawer.error;

import com.kakao.talk.net.okhttp.exception.HttpServerError;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: DrawerForwardException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/drawer/error/DrawerForwardException;", "Lcom/kakao/talk/net/okhttp/exception/HttpServerError;", "e", "<init>", "(Lcom/kakao/talk/net/okhttp/exception/HttpServerError;)V", "", "j", "()Ljava/lang/Integer;", "", "l", "()Ljava/lang/String;", "G", "Lcom/kakao/talk/net/okhttp/exception/HttpServerError;", "getE", "()Lcom/kakao/talk/net/okhttp/exception/HttpServerError;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrawerForwardException extends HttpServerError {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final HttpServerError e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerForwardException(HttpServerError httpServerError) {
        super(httpServerError.c(), httpServerError.getMessage(), httpServerError.i());
        Intrinsics.j(httpServerError, "e");
        this.e = httpServerError;
    }

    public final Integer j() {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            JSONObject jSONObjectOptJSONObject = new JSONObject(d()).optJSONObject("reason");
            objB = Result.b(jSONObjectOptJSONObject != null ? Integer.valueOf(jSONObjectOptJSONObject.optInt("detailCode")) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        return (Integer) (Result.g(objB) ? null : objB);
    }

    public final String l() {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(new JSONObject(this.e.d()).optString("message", ""));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = null;
        }
        return (String) objB;
    }
}
