package com.kakao.talk.db.model.chatlog;

import kotlin.Metadata;

/* JADX INFO: compiled from: MarketWelcomeMessageChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/k;", "Lcom/kakao/talk/db/model/chatlog/c;", "", "message", "<init>", "(Ljava/lang/String;)V", "LOp/c;", "v", "()LOp/c;", "i2", "Ljava/lang/String;", "h1", "()Ljava/lang/String;", "l2", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public String message;

    public k(String str) {
        this.message = str;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    /* JADX INFO: renamed from: h1, reason: from getter */
    public String getMessage() {
        return this.message;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void l2(String str) {
        this.message = str;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public Op.c v() {
        return Op.c.OpenChatMarketWelcomeMessage;
    }
}
