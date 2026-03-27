package ry0;

import an.C1587i;
import com.kakao.talk.db.model.chatlog.c;
import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ry0.C2730t;

/* JADX INFO: renamed from: yn.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UniversalClickHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lyn/d;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "linkData", "Lan/i$b;", "logData", "Lyn/f;", "type", "", "a", "(Landroid/content/Context;Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Lan/i$b;Lyn/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clickUrl", "b", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;Ljava/lang/String;Lan/i$b;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3324d {
    public static final C3324d a = new C3324d();

    /* JADX INFO: renamed from: yn.d$a */
    /* JADX INFO: compiled from: UniversalClickHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.bubble.universal.utils.UniversalClickHelper", f = "UniversalClickHelper.kt", l = {38, 46, 59, 72}, m = "processClick")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public Object I;
        public /* synthetic */ Object J;
        public int L;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.J = obj;
            this.L |= Integer.MIN_VALUE;
            return C3324d.this.a(null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0180, code lost:
    
        if (r0 == r1) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0195 A[PHI: r2 r3 r4 r5 r6 r7 r13
      0x0195: PHI (r2v11 an.i$b) = (r2v9 an.i$b), (r2v13 an.i$b) binds: [B:45:0x0158, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r3v8 com.kakao.talk.bubble.universal.data.model.UniversalLinkData) = 
      (r3v6 com.kakao.talk.bubble.universal.data.model.UniversalLinkData)
      (r3v10 com.kakao.talk.bubble.universal.data.model.UniversalLinkData)
     binds: [B:45:0x0158, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r4v7 com.kakao.talk.db.model.chatlog.c) = (r4v5 com.kakao.talk.db.model.chatlog.c), (r4v9 com.kakao.talk.db.model.chatlog.c) binds: [B:45:0x0158, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r5v7 hp.t) = (r5v5 hp.t), (r5v8 hp.t) binds: [B:45:0x0158, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r6v7 android.content.Context) = (r6v5 android.content.Context), (r6v8 android.content.Context) binds: [B:45:0x0158, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r7v7 yn.d) = (r7v5 yn.d), (r7v8 yn.d) binds: [B:45:0x0158, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r13v9 yn.j) = (r13v5 yn.j), (r13v13 yn.j) binds: [B:45:0x0158, B:50:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.content.Context r14, ry0.C2730t r15, com.kakao.talk.db.model.chatlog.c r16, com.kakao.talk.bubble.universal.data.model.UniversalLinkData r17, an.C1587i.UniversalLogData r18, ry0.EnumC3326f r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3324d.a(android.content.Context, hp.t, com.kakao.talk.db.model.chatlog.c, com.kakao.talk.bubble.universal.data.model.UniversalLinkData, an.i$b, yn.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(C2730t chatRoom, c chatLog, String clickUrl, C1587i.UniversalLogData logData) {
        Op.c cVarV;
        C1587i.a.d(C1587i.a.CLICK, chatRoom, Long.valueOf(chatLog != null ? chatLog.getId() : 0L), (chatLog == null || (cVarV = chatLog.v()) == null) ? 0 : cVarV.getValue(), chatLog != null ? Boolean.valueOf(chatLog.f()) : null, clickUrl, logData, (EnumC2825b.GCM_TAG_BITS_LENGTH & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : null);
    }
}
