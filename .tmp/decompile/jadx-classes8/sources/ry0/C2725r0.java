package ry0;

import Y40.b;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;
import v0.y;

/* JADX INFO: renamed from: hp.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomListApis.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, d2 = {"Lhp/r0;", "", "<init>", "()V", "", "chatRoomId", "a", "(J)Ljava/lang/Long;", "lastLeaveId", "", "c", "(JJ)V", "", "updateSharedMetaNeededChatIds", "b", "(Ljava/util/Set;)V", "Lv0/y;", "Lv0/y;", "lastLeaveIdCache", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2725r0 {
    public static final C2725r0 a = new C2725r0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final y<Long, Long> lastLeaveIdCache = new y<>(5);
    public static final int c = 8;

    /* JADX INFO: renamed from: hp.r0$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomListApis.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListApis$requestGetMetas$1", f = "ChatRoomListApis.kt", l = {57}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public int G;
        public int H;
        public final /* synthetic */ Set<Long> I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Set<Long> set, Continuation<? super M> continuation) {
            super(2, continuation);
            this.I = set;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.I, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:6:0x0021, B:12:0x004f, B:14:0x005c, B:17:0x006a, B:19:0x0070), top: B:56:0x0021 }] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0070 A[Catch: all -> 0x00e8, TRY_LEAVE, TryCatch #1 {all -> 0x00e8, blocks: (B:6:0x0021, B:12:0x004f, B:14:0x005c, B:17:0x006a, B:19:0x0070), top: B:56:0x0021 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0081 A[Catch: all -> 0x00e4, TryCatch #0 {all -> 0x00e4, blocks: (B:21:0x007b, B:23:0x0081, B:25:0x0097, B:27:0x00b3, B:29:0x00bd), top: B:54:0x007b }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00f3  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x014c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006e -> B:36:0x00e8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0076 -> B:54:0x007b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0095 -> B:34:0x00e1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00bb -> B:34:0x00e1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00d7 -> B:33:0x00dc). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:53:0x00e8
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 336
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2725r0.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    @JvmStatic
    public static final Long a(long chatRoomId) {
        return (Long) lastLeaveIdCache.get(Long.valueOf(chatRoomId));
    }

    public final void b(Set<Long> updateSharedMetaNeededChatIds) {
        Intrinsics.j(updateSharedMetaNeededChatIds, "updateSharedMetaNeededChatIds");
        if (updateSharedMetaNeededChatIds.isEmpty()) {
            return;
        }
        i.d(N.a(d0.a().plus(b.a())), (CoroutineContext) null, (O) null, new M(updateSharedMetaNeededChatIds, null), 3, (Object) null);
    }

    public final void c(long chatRoomId, long lastLeaveId) {
        Long lA = a(chatRoomId);
        if (lA == null || lA.longValue() < lastLeaveId) {
            lastLeaveIdCache.put(Long.valueOf(chatRoomId), Long.valueOf(lastLeaveId));
        }
    }
}
