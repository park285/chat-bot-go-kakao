package com.kakao.talk.drawer.error;

import com.kakao.talk.net.okhttp.exception.HttpServerError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerForwardException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/talk/drawer/error/WarehouseForwardException;", "Lcom/kakao/talk/net/okhttp/exception/HttpServerError;", "e", "<init>", "(Lcom/kakao/talk/net/okhttp/exception/HttpServerError;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WarehouseForwardException extends HttpServerError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WarehouseForwardException(HttpServerError httpServerError) {
        super(httpServerError.c(), httpServerError.getMessage(), httpServerError.i());
        Intrinsics.j(httpServerError, "e");
    }
}
