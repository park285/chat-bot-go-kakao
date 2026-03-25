package Yt;

import kotlin.Metadata;

/* JADX INFO: compiled from: ExpiringMediaItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0004\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, d2 = {"LYt/f;", "", "", "d", "()Z", "Lcom/kakao/talk/db/model/chatlog/c;", "h", "()Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "a", "()I", "chatLogCreatedAt", "", "getSize", "()J", "size", "e", "isMediaExpired", "LYt/e;", "LYt/i;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f {
    int a();

    boolean d();

    boolean e();

    long getSize();

    com.kakao.talk.db.model.chatlog.c h();
}
