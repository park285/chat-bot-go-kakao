package Cq;

import Bq.MediaStoreImageItem;
import Bq.MediaStoreVideoItem;
import Bq.g;
import androidx.paging.g0;
import androidx.paging.h0;
import androidx.paging.p0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C3336a;
import uy0.h;
import vq.EnumC3303a;
import xq.C3312a;
import zq.MediaStoreData;

/* JADX INFO: compiled from: GetMediaPagingDataUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001 B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JR\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086B¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u0013*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"LCq/f;", "", "Lyq/a;", "mediaStoreDataSource", "<init>", "(Lyq/a;)V", "", "bucketId", "", "Lvq/a;", "acceptedTypes", "Landroidx/paging/g0;", "pagingConfig", "", "hasCamera", "", "limitCount", "Luy0/g;", "Landroidx/paging/h0;", "LBq/d;", "h", "(JLjava/util/List;Landroidx/paging/g0;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "()V", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzq/a;", "j", "(Lzq/a;)LBq/d;", "a", "Lyq/a;", "g", "()Lyq/a;", "b", "I", "d", "()I", "setAllMediaCount", "(I)V", "allMediaCount", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class f {
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C3336a mediaStoreDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int allMediaCount;

    /* JADX INFO: compiled from: GetMediaPagingDataUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements uy0.g<h0<Bq.d>> {
        public final /* synthetic */ uy0.g C;
        public final /* synthetic */ f D;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;
            public final /* synthetic */ f D;

            /* JADX INFO: renamed from: Cq.f$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.media.domain.usecase.GetMediaPagingDataUseCase$invoke$$inlined$map$1$2", f = "GetMediaPagingDataUseCase.kt", l = {50}, m = "emit")
            public static final class C0009a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0009a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar, f fVar) {
                this.C = hVar;
                this.D = fVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof Cq.f.c.a.C0009a
                    if (r0 == 0) goto L13
                    r0 = r7
                    Cq.f$c$a$a r0 = (Cq.f.c.a.C0009a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Cq.f$c$a$a r0 = new Cq.f$c$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r7)
                    goto L4d
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.b(r7)
                    uy0.h r7 = r5.C
                    androidx.paging.h0 r6 = (androidx.paging.h0) r6
                    Cq.f$e r2 = new Cq.f$e
                    Cq.f r5 = r5.D
                    r4 = 0
                    r2.<init>(r4)
                    androidx.paging.h0 r5 = androidx.paging.l0.h(r6, r2)
                    r0.D = r3
                    java.lang.Object r5 = r7.emit(r5, r0)
                    if (r5 != r1) goto L4d
                    return r1
                L4d:
                    kotlin.Unit r5 = kotlin.Unit.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: Cq.f.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(uy0.g gVar, f fVar) {
            this.C = gVar;
            this.D = fVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: GetMediaPagingDataUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.domain.usecase.GetMediaPagingDataUseCase", f = "GetMediaPagingDataUseCase.kt", l = {36, 38}, m = "invoke")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public long G;
        public boolean H;
        public int I;
        public /* synthetic */ Object J;
        public int L;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.J = obj;
            this.L |= Integer.MIN_VALUE;
            return f.this.h(0L, null, null, false, 0, this);
        }
    }

    /* JADX INFO: compiled from: GetMediaPagingDataUseCase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lzq/a;", "item", "LBq/d;", "<anonymous>", "(Lzq/a;)LBq/d;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.domain.usecase.GetMediaPagingDataUseCase$invoke$3$1", f = "GetMediaPagingDataUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<MediaStoreData, Continuation<? super Bq.d>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(MediaStoreData mediaStoreData, Continuation<? super Bq.d> continuation) {
            return create(mediaStoreData, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = f.this.new e(continuation);
            eVar.D = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return f.this.j((MediaStoreData) this.D);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f() {
        C3336a c3336a = null;
        this(c3336a, 1, c3336a);
    }

    public static final p0 i(f fVar, long j, List list, g0 g0Var, boolean z, int i) {
        return new C3312a(fVar.mediaStoreDataSource, j, list, g0Var.a, g0Var.c, z, i);
    }

    public final void c() {
        this.mediaStoreDataSource.e();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getAllMediaCount() {
        return this.allMediaCount;
    }

    public final Object e(List<? extends EnumC3303a> list, Continuation<? super Integer> continuation) {
        return this.mediaStoreDataSource.f(Long.MIN_VALUE, list, continuation);
    }

    public final Object f(Continuation<? super g0> continuation) {
        int i = i50.b.a.b() ? 200 : 1000;
        return new g0(i, i, true, i * 2, 0, 0, 48, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final C3336a getMediaStoreDataSource() {
        return this.mediaStoreDataSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(long r11, java.util.List<? extends vq.EnumC3303a> r13, androidx.paging.g0 r14, boolean r15, int r16, kotlin.coroutines.Continuation<? super uy0.g<androidx.paging.h0<Bq.d>>> r17) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Cq.f.h(long, java.util.List, androidx.paging.g0, boolean, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Bq.d j(MediaStoreData mediaStoreData) throws NoWhenBranchMatchedException {
        g gVarA = Bq.h.a(mediaStoreData.getMediaType());
        int i = b.a[gVarA.ordinal()];
        if (i == 1) {
            return new MediaStoreImageItem(mediaStoreData.getId(), mediaStoreData.getUri(), mediaStoreData.getPath(), mediaStoreData.getDisplayName(), mediaStoreData.getBucketDisplayName(), gVarA, mediaStoreData.getDateModified(), mediaStoreData.getSize(), mediaStoreData.getMimeType());
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        long id = mediaStoreData.getId();
        String uri = mediaStoreData.getUri();
        String path = mediaStoreData.getPath();
        String displayName = mediaStoreData.getDisplayName();
        String bucketDisplayName = mediaStoreData.getBucketDisplayName();
        long dateModified = mediaStoreData.getDateModified();
        long size = mediaStoreData.getSize();
        String mimeType = mediaStoreData.getMimeType();
        Integer duration = mediaStoreData.getDuration();
        return new MediaStoreVideoItem(id, uri, path, displayName, bucketDisplayName, gVarA, dateModified, size, mimeType, duration != null ? duration.intValue() : -1);
    }

    public f(C3336a c3336a) {
        Intrinsics.j(c3336a, "mediaStoreDataSource");
        this.mediaStoreDataSource = c3336a;
    }

    public /* synthetic */ f(C3336a c3336a, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C3336a(null, 1, null) : c3336a);
    }
}
