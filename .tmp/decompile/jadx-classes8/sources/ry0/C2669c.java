package ry0;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.g;
import uy0.h;

/* JADX INFO: renamed from: hp.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AllChatRoomListRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR'\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lhp/c;", "Lhp/L0;", "Lhp/n0;", "chatRoomDataSource", "Lhp/g;", "ref", "<init>", "(Lhp/n0;Lhp/g;)V", "", "message", "", "s", "(Ljava/lang/String;)V", "Luy0/g;", "", "Lhp/t;", "p", "Lkotlin/Lazy;", "o", "()Luy0/g;", "chatRooms", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2669c extends AbstractC2608L0 {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy chatRooms;

    /* JADX INFO: renamed from: hp.c$a */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements g<List<C2730t>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: hp.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0388a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: hp.c$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.AllChatRoomListRepositoryImpl$chatRooms_delegate$lambda$1$$inlined$map$1$2", f = "AllChatRoomListRepository.kt", l = {50}, m = "emit")
            public static final class C0389a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0389a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0388a.this.emit(null, this);
                }
            }

            public C0388a(h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof ry0.C2669c.a.C0388a.C0389a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.c$a$a$a r0 = (ry0.C2669c.a.C0388a.C0389a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.c$a$a$a r0 = new hp.c$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L4d
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    hp.o r5 = (ry0.ChatMapDiffResult) r5
                    java.util.Map r5 = r5.a()
                    java.util.Collection r5 = r5.values()
                    java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r5)
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4d
                    return r1
                L4d:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2669c.a.C0388a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0388a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    public /* synthetic */ C2669c(InterfaceC2711n0 interfaceC2711n0, EnumC2683g enumC2683g, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C2663a() : interfaceC2711n0, (i & 2) != 0 ? EnumC2683g.UNKNOWN : enumC2683g);
    }

    public static final g w(C2669c c2669c) {
        return new a(c2669c.n());
    }

    @Override // ry0.AbstractC2608L0
    public g<List<C2730t>> o() {
        return (g) this.chatRooms.getValue();
    }

    @Override // ry0.AbstractC2608L0
    public void s(String message) {
        Intrinsics.j(message, "message");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2669c(InterfaceC2711n0 interfaceC2711n0, EnumC2683g enumC2683g) {
        super(interfaceC2711n0, enumC2683g);
        Intrinsics.j(interfaceC2711n0, "chatRoomDataSource");
        Intrinsics.j(enumC2683g, "ref");
        this.chatRooms = LazyKt__LazyJVMKt.b(new Function0() { // from class: hp.b
            public final Object invoke() {
                return C2669c.w(this.C);
            }
        });
    }
}
