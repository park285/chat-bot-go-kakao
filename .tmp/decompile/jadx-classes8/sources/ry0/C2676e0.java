package ry0;

import gN.u;
import hN.q;
import java.util.HashMap;
import java.util.Map;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mf.O3;
import rx0.a;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: hp.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomBadgeTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhp/e0;", "", "<init>", "()V", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhp/t;", "chatRoom", "", "mt", "lt", "", "unreadCount", "", "", "a", "(Lhp/t;JJI)Ljava/util/Map;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2676e0 {
    public static final C2676e0 a = new C2676e0();

    /* JADX INFO: renamed from: hp.e0$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomBadgeTracker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomBadgeTracker$snap$2", f = "ChatRoomBadgeTracker.kt", l = {20}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public long F;
        public int G;
        public /* synthetic */ Object H;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m = new M(continuation);
            m.H = obj;
            return m;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00f6  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ac -> B:26:0x00b1). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2676e0.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public final Map<String, String> a(C2730t chatRoom, long mt, long lt, int unreadCount) {
        Intrinsics.j(chatRoom, "chatRoom");
        HashMap map = new HashMap();
        map.put("t", EnumC2843a.INSTANCE.d(chatRoom));
        map.put("as", chatRoom.s0().W() ? "on" : "off");
        map.put("fs", chatRoom.u2() ? "on" : "off");
        map.put("mt", String.valueOf(mt));
        map.put("lt", String.valueOf(lt));
        map.put("m", String.valueOf(unreadCount));
        map.put("tb", u.a.a(q.z(), false, 1, (Object) null) ? O3.q(chatRoom) ? "o" : "n" : "c");
        return map;
    }

    public final Object b(Continuation<? super Unit> continuation) {
        Object objG = i.g(d0.b(), new M(null), continuation);
        return objG == a.f() ? objG : Unit.a;
    }
}
