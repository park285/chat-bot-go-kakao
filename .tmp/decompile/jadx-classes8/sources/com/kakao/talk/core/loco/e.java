package com.kakao.talk.core.loco;

import kotlin.Metadata;

/* JADX INFO: compiled from: LocoContext.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u0000 \n2\u00020\u0001:\u0002\u0007\u0005J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/core/loco/e;", "", "", "freeze", "", "a", "(Z)V", "b", "()Z", "isFrozen", "E0", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e {

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoContext.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/e$a;", "", "<init>", "()V", "Lcom/kakao/talk/core/loco/e;", "a", "()Lcom/kakao/talk/core/loco/e;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        public final e a() {
            return new b();
        }
    }

    /* JADX INFO: compiled from: LocoContext.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/core/loco/e$b;", "Lcom/kakao/talk/core/loco/e;", "<init>", "()V", "", "freeze", "", "a", "(Z)V", "C", "Z", "b", "()Z", "isFrozen", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements e {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public boolean freeze;

        @Override // com.kakao.talk.core.loco.e
        public void a(boolean freeze) {
            this.freeze = freeze;
        }

        @Override // com.kakao.talk.core.loco.e
        /* JADX INFO: renamed from: b, reason: from getter */
        public boolean getFreeze() {
            return this.freeze;
        }
    }

    void a(boolean freeze);

    /* JADX INFO: renamed from: b */
    boolean getFreeze();
}
