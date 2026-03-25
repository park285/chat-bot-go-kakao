package ry0;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.A0;
import ry0.M;
import ry0.N;
import ry0.V0;
import ry0.d0;
import uy0.G;
import uy0.M;
import uy0.g;
import uy0.h;
import uy0.i;

/* JADX INFO: renamed from: hp.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NormalChatRoomListRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R&\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lhp/i1;", "Lhp/L0;", "Lry0/M;", "scope", "Lhp/n0;", "chatRoomDataSource", "Lhp/g;", "ref", "<init>", "(Lry0/M;Lhp/n0;Lhp/g;)V", "", "message", "", "s", "(Ljava/lang/String;)V", "", "p", "Z", "isFirstLoad", "Luy0/G;", "", "Lhp/t;", "q", "Luy0/G;", "x", "()Luy0/G;", "chatRooms", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2691i1 extends AbstractC2608L0 {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean isFirstLoad;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final G<List<C2730t>> chatRooms;

    /* JADX INFO: renamed from: hp.i1$a */
    /* JADX INFO: compiled from: NormalChatRoomListRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC2714o0.values().length];
            try {
                iArr[EnumC2714o0.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2714o0.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2714o0.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2714o0.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: hp.i1$b */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements g<ChatMapDiffResult> {
        public final /* synthetic */ g C;
        public final /* synthetic */ C2691i1 D;

        /* JADX INFO: renamed from: hp.i1$b$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;
            public final /* synthetic */ C2691i1 D;

            /* JADX INFO: renamed from: hp.i1$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.NormalChatRoomListRepositoryImpl$special$$inlined$filter$1$2", f = "NormalChatRoomListRepository.kt", l = {50}, m = "emit")
            public static final class C0407a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0407a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar, C2691i1 c2691i1) {
                this.C = hVar;
                this.D = c2691i1;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) throws kotlin.NoWhenBranchMatchedException {
                /*
                    r9 = this;
                    boolean r0 = r11 instanceof ry0.C2691i1.b.a.C0407a
                    if (r0 == 0) goto L13
                    r0 = r11
                    hp.i1$b$a$a r0 = (ry0.C2691i1.b.a.C0407a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.i1$b$a$a r0 = new hp.i1$b$a$a
                    r0.<init>(r11)
                L18:
                    java.lang.Object r11 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L32
                    if (r2 != r3) goto L2a
                    kotlin.ResultKt.b(r11)
                    goto Lc2
                L2a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L32:
                    kotlin.ResultKt.b(r11)
                    uy0.h r11 = r9.C
                    r2 = r10
                    hp.o r2 = (ry0.ChatMapDiffResult) r2
                    hp.i1 r4 = r9.D
                    java.util.concurrent.atomic.AtomicBoolean r5 = r4.getIsPagingEnable()
                    boolean r5 = r5.get()
                    hp.o0 r6 = r2.getDiffType()
                    java.lang.StringBuilder r7 = new java.lang.StringBuilder
                    r7.<init>()
                    java.lang.String r8 = "normalChatRoom isFirstPagingEnable "
                    r7.append(r8)
                    r7.append(r5)
                    java.lang.String r5 = ", diffType : "
                    r7.append(r5)
                    r7.append(r6)
                    java.lang.String r5 = r7.toString()
                    r4.s(r5)
                    hp.i1 r4 = r9.D
                    boolean r4 = ry0.C2691i1.v(r4)
                    r5 = 0
                    if (r4 == 0) goto L74
                    hp.i1 r9 = r9.D
                    ry0.C2691i1.w(r9, r5)
                    r5 = r3
                    goto Lb7
                L74:
                    hp.o0 r2 = r2.getDiffType()
                    int[] r4 = ry0.C2691i1.a.a
                    int r2 = r2.ordinal()
                    r2 = r4[r2]
                    if (r2 == r3) goto L93
                    r4 = 2
                    if (r2 == r4) goto L93
                    r4 = 3
                    if (r2 == r4) goto L92
                    r4 = 4
                    if (r2 != r4) goto L8c
                    goto L92
                L8c:
                    kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
                    r9.<init>()
                    throw r9
                L92:
                    r5 = r3
                L93:
                    hp.i1 r9 = r9.D
                    java.util.concurrent.atomic.AtomicBoolean r2 = r9.getIsPagingEnable()
                    boolean r2 = r2.get()
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    r4.append(r8)
                    r4.append(r2)
                    java.lang.String r2 = " filter : "
                    r4.append(r2)
                    r4.append(r5)
                    java.lang.String r2 = r4.toString()
                    r9.s(r2)
                Lb7:
                    if (r5 == 0) goto Lc2
                    r0.D = r3
                    java.lang.Object r9 = r11.emit(r10, r0)
                    if (r9 != r1) goto Lc2
                    return r1
                Lc2:
                    kotlin.Unit r9 = kotlin.Unit.a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2691i1.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(g gVar, C2691i1 c2691i1) {
            this.C = gVar;
            this.D = c2691i1;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: hp.i1$c */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements g<List<C2730t>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: hp.i1$c$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: hp.i1$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.chatroom.NormalChatRoomListRepositoryImpl$special$$inlined$map$1$2", f = "NormalChatRoomListRepository.kt", l = {50}, m = "emit")
            public static final class C0408a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0408a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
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
                    boolean r0 = r6 instanceof ry0.C2691i1.c.a.C0408a
                    if (r0 == 0) goto L13
                    r0 = r6
                    hp.i1$c$a$a r0 = (ry0.C2691i1.c.a.C0408a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    hp.i1$c$a$a r0 = new hp.i1$c$a$a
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
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2691i1.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    public C2691i1() {
        this(null, null, null, 7, null);
    }

    @Override // ry0.AbstractC2608L0
    public void s(String message) {
        Intrinsics.j(message, "message");
    }

    @Override // ry0.AbstractC2608L0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public G<List<C2730t>> o() {
        return this.chatRooms;
    }

    public /* synthetic */ C2691i1(M m, InterfaceC2711n0 interfaceC2711n0, EnumC2683g enumC2683g, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? N.a(V0.b((A0) null, 1, (Object) null).plus(d0.b())) : m, (i & 2) != 0 ? new C2688h1() : interfaceC2711n0, (i & 4) != 0 ? EnumC2683g.UNKNOWN : enumC2683g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2691i1(M m, InterfaceC2711n0 interfaceC2711n0, EnumC2683g enumC2683g) {
        super(interfaceC2711n0, enumC2683g);
        Intrinsics.j(m, "scope");
        Intrinsics.j(interfaceC2711n0, "chatRoomDataSource");
        Intrinsics.j(enumC2683g, "ref");
        this.isFirstLoad = true;
        this.chatRooms = i.o0(new c(new b(n(), this)), m, M.a.b(uy0.M.a, 0L, 0L, 2, (Object) null), 1);
    }
}
