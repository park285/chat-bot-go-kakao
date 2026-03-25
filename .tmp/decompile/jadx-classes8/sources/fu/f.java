package fu;

import Au.n;
import Pj.H;
import Pj.O;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.EnumC1925a;
import uy0.Q;
import uy0.T;

/* JADX INFO: compiled from: ExpiringMediaJumpToChatLogHandler.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016¨\u0006\u0018"}, d2 = {"Lfu/f;", "LPj/O;", "Lkotlin/Function0;", "LAu/n;", "getItem", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "LPj/H$a;", "d", "()LPj/H$a;", "Landroid/content/Context;", "context", "jumpInfo", "", "c", "(Landroid/content/Context;LPj/H$a;)V", "a", "Lkotlin/jvm/functions/Function0;", "Luy0/Q;", "", "b", "Luy0/Q;", "()Luy0/Q;", "isEnabled", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f extends O {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function0<n> getItem;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Q<Boolean> isEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public f(Function0<? extends n> function0) {
        Intrinsics.j(function0, "getItem");
        this.getItem = function0;
        this.isEnabled = T.a(Boolean.TRUE);
    }

    public Q<Boolean> a() {
        return this.isEnabled;
    }

    public void c(Context context, H.a jumpInfo) {
        Intrinsics.j(context, "context");
        Intrinsics.j(jumpInfo, "jumpInfo");
        EnumC1925a.C074.action(1).h();
        super.c(context, jumpInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Pj.H.a d() {
        /*
            r10 = this;
            kotlin.jvm.functions.Function0<Au.n> r10 = r10.getItem
            java.lang.Object r10 = r10.invoke()
            Au.n r10 = (Au.n) r10
            r0 = 0
            if (r10 != 0) goto Lc
            return r0
        Lc:
            boolean r1 = r10 instanceof com.kakao.talk.db.model.chatlog.c
            if (r1 == 0) goto L1d
            r2 = r10
            com.kakao.talk.db.model.chatlog.c r2 = (com.kakao.talk.db.model.chatlog.c) r2
            long r2 = r2.getId()
        L17:
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r4 = r2
            goto L2a
        L1d:
            boolean r2 = r10 instanceof com.kakao.talk.drawer.model.Media
            if (r2 == 0) goto L29
            r2 = r10
            com.kakao.talk.drawer.model.Media r2 = (com.kakao.talk.drawer.model.Media) r2
            long r2 = r2.getContentLogId()
            goto L17
        L29:
            r4 = r0
        L2a:
            if (r1 == 0) goto L39
            r2 = r10
            com.kakao.talk.db.model.chatlog.c r2 = (com.kakao.talk.db.model.chatlog.c) r2
            long r2 = r2.getChatRoomId()
        L33:
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r5 = r2
            goto L46
        L39:
            boolean r2 = r10 instanceof com.kakao.talk.drawer.model.Media
            if (r2 == 0) goto L45
            r2 = r10
            com.kakao.talk.drawer.model.Media r2 = (com.kakao.talk.drawer.model.Media) r2
            long r2 = r2.getChatId()
            goto L33
        L45:
            r5 = r0
        L46:
            if (r1 == 0) goto L59
            r0 = r10
            com.kakao.talk.db.model.chatlog.c r0 = (com.kakao.talk.db.model.chatlog.c) r0
            Op.c r0 = r0.v()
        L4f:
            int r0 = r0.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L57:
            r6 = r0
            goto L69
        L59:
            boolean r2 = r10 instanceof com.kakao.talk.drawer.model.Media
            if (r2 == 0) goto L57
            r0 = r10
            com.kakao.talk.drawer.model.Media r0 = (com.kakao.talk.drawer.model.Media) r0
            Au.c r0 = r0.getContentType()
            Op.c r0 = Au.G.a(r0)
            goto L4f
        L69:
            if (r1 == 0) goto L73
            r0 = r10
            com.kakao.talk.db.model.chatlog.c r0 = (com.kakao.talk.db.model.chatlog.c) r0
            int r0 = r0.getScope()
            goto L79
        L73:
            Op.b$a r0 = Op.b.INSTANCE
            int r0 = r0.b()
        L79:
            if (r1 == 0) goto L83
            com.kakao.talk.db.model.chatlog.c r10 = (com.kakao.talk.db.model.chatlog.c) r10
            java.lang.Long r10 = r10.s1()
        L81:
            r8 = r10
            goto L8a
        L83:
            r1 = 0
            java.lang.Long r10 = java.lang.Long.valueOf(r1)
            goto L81
        L8a:
            Pj.H$a r3 = new Pj.H$a
            Op.b r7 = Op.b.d(r0)
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fu.f.d():Pj.H$a");
    }
}
