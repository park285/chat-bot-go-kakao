package ry0;

import com.kakao.talk.manager.send.m;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: renamed from: Fp.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Broadcastable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u0082\u0001\t\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"LFp/c;", "", "Lcom/kakao/talk/manager/send/m;", "listener", "", "userId", "", "a", "(Lcom/kakao/talk/manager/send/m;J)V", "chatRoomId", "b", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setForwardExtra", "(Lorg/json/JSONObject;)V", "forwardExtra", "LFp/j;", "LFp/n;", "LFp/q;", "LFp/r;", "LFp/u;", "LFp/A;", "LFp/G;", "LFp/H;", "LFp/K;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC0663c {
    void a(m listener, long userId) throws Exception;

    void b(m listener, long chatRoomId) throws Exception;

    JSONObject c();
}
