package Or;

import Qr.BlockedUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.N;
import ry0.d0;
import uy0.M;
import uy0.Q;
import uy0.g;
import uy0.h;
import uy0.i;

/* JADX INFO: compiled from: BlockedUserRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\n2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R&\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010%R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010'¨\u0006)"}, d2 = {"LOr/a;", "LRr/a;", "LJr/a;", "blockedUserLocalDataSource", "<init>", "(LJr/a;)V", "", "", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "e", "()Luy0/g;", "LQr/a;", "g", "userId", "c", "(J)Luy0/g;", "f", "(J)LQr/a;", "j", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d", "i", "(J)Z", "full", "isPlusFull", "addList", "deleteIds", "deletePlusIds", "b", "(ZZLjava/util/List;Ljava/util/List;Ljava/util/List;)Z", "a", "LJr/a;", "Luy0/Q;", "", "Luy0/Q;", "allBlockFriendFlow", "()Ljava/util/Map;", "allBlockUser", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a implements Rr.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Jr.a blockedUserLocalDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Q<Map<Long, BlockedUser>> allBlockFriendFlow;

    /* JADX INFO: renamed from: Or.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BlockedUserRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.BlockedUserRepositoryImpl", f = "BlockedUserRepositoryImpl.kt", l = {32}, m = "getAllBlockedIds")
    public static final class C0099a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0099a(Continuation<? super C0099a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return a.this.h(this);
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements g<List<? extends BlockedUser>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0100a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.a$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.BlockedUserRepositoryImpl$getAllBlockedUsersFlow$$inlined$map$1$2", f = "BlockedUserRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0101a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0101a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0100a.this.emit(null, this);
                }
            }

            public C0100a(h hVar) {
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
                    boolean r0 = r6 instanceof Or.a.b.C0100a.C0101a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Or.a$b$a$a r0 = (Or.a.b.C0100a.C0101a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.a$b$a$a r0 = new Or.a$b$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L66
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    java.util.List r5 = (java.util.List) r5
                    java.lang.Iterable r5 = (java.lang.Iterable) r5
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r2 = 10
                    int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r5, r2)
                    r6.<init>(r2)
                    java.util.Iterator r5 = r5.iterator()
                L49:
                    boolean r2 = r5.hasNext()
                    if (r2 == 0) goto L5d
                    java.lang.Object r2 = r5.next()
                    Kr.a r2 = (Kr.BlockedUserEntity) r2
                    Qr.a r2 = Qr.b.b(r2)
                    r6.add(r2)
                    goto L49
                L5d:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L66
                    return r1
                L66:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.a.b.C0100a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0100a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements g<BlockedUser> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0102a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.a$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.BlockedUserRepositoryImpl$getBlockUserFlow$$inlined$map$1$2", f = "BlockedUserRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0103a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0103a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0102a.this.emit(null, this);
                }
            }

            public C0102a(h hVar) {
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
                    boolean r0 = r6 instanceof Or.a.c.C0102a.C0103a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Or.a$c$a$a r0 = (Or.a.c.C0102a.C0103a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.a$c$a$a r0 = new Or.a$c$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L49
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    Kr.a r5 = (Kr.BlockedUserEntity) r5
                    if (r5 == 0) goto L3f
                    Qr.a r5 = Qr.b.b(r5)
                    goto L40
                L3f:
                    r5 = 0
                L40:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L49
                    return r1
                L49:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.a.c.C0102a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0102a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: BlockedUserRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.BlockedUserRepositoryImpl", f = "BlockedUserRepositoryImpl.kt", l = {56}, m = "getBlockedUser")
    public static final class d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return a.this.j(0L, this);
        }
    }

    /* JADX INFO: compiled from: BlockedUserRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.BlockedUserRepositoryImpl", f = "BlockedUserRepositoryImpl.kt", l = {61}, m = "isBlocked")
    public static final class e extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return a.this.d(0L, this);
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f implements g<Map<Long, ? extends BlockedUser>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.a$f$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0104a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.a$f$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.BlockedUserRepositoryImpl$special$$inlined$map$1$2", f = "BlockedUserRepositoryImpl.kt", l = {50}, m = "emit")
            public static final class C0105a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0105a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return C0104a.this.emit(null, this);
                }
            }

            public C0104a(h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof Or.a.f.C0104a.C0105a
                    if (r0 == 0) goto L13
                    r0 = r8
                    Or.a$f$a$a r0 = (Or.a.f.C0104a.C0105a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.a$f$a$a r0 = new Or.a$f$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r8)
                    goto L96
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.b(r8)
                    uy0.h r6 = r6.C
                    java.util.List r7 = (java.util.List) r7
                    java.lang.Iterable r7 = (java.lang.Iterable) r7
                    java.util.ArrayList r8 = new java.util.ArrayList
                    r2 = 10
                    int r4 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r7, r2)
                    r8.<init>(r4)
                    java.util.Iterator r7 = r7.iterator()
                L49:
                    boolean r4 = r7.hasNext()
                    if (r4 == 0) goto L5d
                    java.lang.Object r4 = r7.next()
                    Kr.a r4 = (Kr.BlockedUserEntity) r4
                    Qr.a r4 = Qr.b.b(r4)
                    r8.add(r4)
                    goto L49
                L5d:
                    int r7 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r8, r2)
                    int r7 = kotlin.collections.v.e(r7)
                    r2 = 16
                    int r7 = kotlin.ranges.b.h(r7, r2)
                    java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                    r2.<init>(r7)
                    java.util.Iterator r7 = r8.iterator()
                L74:
                    boolean r8 = r7.hasNext()
                    if (r8 == 0) goto L8d
                    java.lang.Object r8 = r7.next()
                    r4 = r8
                    Qr.a r4 = (Qr.BlockedUser) r4
                    long r4 = r4.getUserId()
                    java.lang.Long r4 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
                    r2.put(r4, r8)
                    goto L74
                L8d:
                    r0.D = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L96
                    return r1
                L96:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.a.f.C0104a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public f(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new C0104a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    public a(Jr.a aVar) {
        Intrinsics.j(aVar, "blockedUserLocalDataSource");
        this.blockedUserLocalDataSource = aVar;
        this.allBlockFriendFlow = i.r0(new f(aVar.c()), N.a(d0.b()), M.a.c(), w.j());
    }

    @Override // Rr.a
    public Map<Long, BlockedUser> a() {
        return (Map) this.allBlockFriendFlow.getValue();
    }

    @Override // Rr.a
    public boolean b(boolean full, boolean isPlusFull, List<BlockedUser> addList, List<Long> deleteIds, List<Long> deletePlusIds) {
        Intrinsics.j(addList, "addList");
        Intrinsics.j(deleteIds, "deleteIds");
        Intrinsics.j(deletePlusIds, "deletePlusIds");
        Jr.a aVar = this.blockedUserLocalDataSource;
        List<BlockedUser> list = addList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Qr.b.a((BlockedUser) it.next()));
        }
        Object objG = aVar.g(full, isPlusFull, arrayList, deleteIds, deletePlusIds);
        Boolean bool = Boolean.FALSE;
        if (Result.g(objG)) {
            objG = bool;
        }
        return ((Boolean) objG).booleanValue();
    }

    @Override // Rr.a
    public g<BlockedUser> c(long userId) {
        return new c(this.blockedUserLocalDataSource.d(userId));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(long r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.a.e
            if (r0 == 0) goto L13
            r0 = r7
            Or.a$e r0 = (Or.a.e) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.a$e r0 = new Or.a$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r7)
            Jr.a r4 = r4.blockedUserLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.f(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            boolean r6 = kotlin.Result.g(r4)
            if (r6 == 0) goto L51
            return r5
        L51:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.a.d(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.a
    public g<List<Long>> e() {
        return this.blockedUserLocalDataSource.b();
    }

    @Override // Rr.a
    public BlockedUser f(long userId) {
        return (BlockedUser) ((Map) this.allBlockFriendFlow.getValue()).get(Long.valueOf(userId));
    }

    @Override // Rr.a
    public g<List<BlockedUser>> g() {
        return new b(this.blockedUserLocalDataSource.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Or.a.C0099a
            if (r0 == 0) goto L13
            r0 = r5
            Or.a$a r0 = (Or.a.C0099a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.a$a r0 = new Or.a$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r5)
            Jr.a r4 = r4.blockedUserLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.a(r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.g(r4)
            if (r0 == 0) goto L50
            return r5
        L50:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.a.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.a
    public boolean i(long userId) {
        return a().containsKey(Long.valueOf(userId));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(long r5, kotlin.coroutines.Continuation<? super Qr.BlockedUser> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.a.d
            if (r0 == 0) goto L13
            r0 = r7
            Or.a$d r0 = (Or.a.d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.a$d r0 = new Or.a$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r7)
            Jr.a r4 = r4.blockedUserLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.e(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            boolean r5 = kotlin.Result.h(r4)
            r6 = 0
            if (r5 == 0) goto L56
            Kr.a r4 = (Kr.BlockedUserEntity) r4
            if (r4 == 0) goto L55
            Qr.a r4 = Qr.b.b(r4)
            goto L56
        L55:
            r4 = r6
        L56:
            java.lang.Object r4 = kotlin.Result.b(r4)
            boolean r5 = kotlin.Result.g(r4)
            if (r5 == 0) goto L61
            return r6
        L61:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.a.j(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
