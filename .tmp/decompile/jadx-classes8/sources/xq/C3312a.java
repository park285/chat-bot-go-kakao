package xq;

import androidx.paging.p0;
import androidx.paging.q0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C3336a;
import vq.EnumC3303a;
import zq.MediaStoreData;

/* JADX INFO: renamed from: xq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStorePagingSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BM\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0082@¢\u0006\u0004\b\u001b\u0010\u0016J*\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0082@¢\u0006\u0004\b\u001c\u0010\u0016J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010!\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001d\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0002¢\u0006\u0004\b!\u0010\"J-\u0010$\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010#\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010%J1\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020&2\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010(J-\u0010*\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010)\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00105R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00103R\u0016\u0010#\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u001a\u0010:\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b.\u00109¨\u0006;"}, d2 = {"Lxq/a;", "Landroidx/paging/p0;", "", "Lzq/a;", "Lyq/a;", "mediaStoreDataSource", "", "bucketId", "", "Lvq/a;", "acceptedTypes", "pageSize", "", "enablePlaceholders", "hasCamera", "limitCount", "<init>", "(Lyq/a;JLjava/util/List;IZZI)V", "Landroidx/paging/p0$a;", "params", "Landroidx/paging/p0$b;", "g", "(Landroidx/paging/p0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/q0;", "state", "q", "(Landroidx/paging/q0;)Ljava/lang/Integer;", "r", "s", "startIndex", "p", "(I)Ljava/lang/Integer;", "items", "o", "(ILjava/util/List;)Ljava/lang/Integer;", "totalCount", "m", "(ILandroidx/paging/p0$a;I)I", "Lkotlin/Pair;", "l", "(ILandroidx/paging/p0$a;)Lkotlin/Pair;", "initialLoadPosition", "n", "(Landroidx/paging/p0$a;II)I", "b", "Lyq/a;", "c", "J", "d", "Ljava/util/List;", "e", "I", "f", "Z", "h", "i", "j", "()Z", "jumpingSupported", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3312a extends p0<Integer, MediaStoreData> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C3336a mediaStoreDataSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long bucketId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<EnumC3303a> acceptedTypes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int pageSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean enablePlaceholders;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean hasCamera;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int limitCount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int totalCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean jumpingSupported;

    /* JADX INFO: renamed from: xq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaStorePagingSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.data.MediaStorePagingSource", f = "MediaStorePagingSource.kt", l = {34, 43, 49}, m = "loadInitial")
    public static final class C0508a extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public /* synthetic */ Object G;
        public int I;

        public C0508a(Continuation<? super C0508a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C3312a.this.r(null, this);
        }
    }

    /* JADX INFO: renamed from: xq.a$b */
    /* JADX INFO: compiled from: MediaStorePagingSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.data.MediaStorePagingSource", f = "MediaStorePagingSource.kt", l = {81}, m = "loadNonInitial")
    public static final class b extends ContinuationImpl {
        public Object C;
        public int D;
        public /* synthetic */ Object E;
        public int G;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C3312a.this.s(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3312a(C3336a c3336a, long j, List<? extends EnumC3303a> list, int i, boolean z, boolean z2, int i2) {
        Intrinsics.j(c3336a, "mediaStoreDataSource");
        Intrinsics.j(list, "acceptedTypes");
        this.mediaStoreDataSource = c3336a;
        this.bucketId = j;
        this.acceptedTypes = list;
        this.pageSize = i;
        this.enablePlaceholders = z;
        this.hasCamera = z2;
        this.limitCount = i2;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getJumpingSupported() {
        return this.jumpingSupported;
    }

    public Object g(p0.a<Integer> aVar, Continuation<? super p0.b<Integer, MediaStoreData>> continuation) {
        return aVar instanceof p0.a.d ? r(aVar, continuation) : s(aVar, continuation);
    }

    public final Pair<Integer, Integer> l(int pageSize, p0.a<Integer> params) {
        int iMax;
        int iB = params.b();
        Integer num = (Integer) params.a();
        int i = 0;
        if (num != null) {
            int iIntValue = num.intValue();
            if (params.c()) {
                iB = Math.max(iB / pageSize, 2) * pageSize;
                iMax = Math.max(0, ((iIntValue - (iB / 2)) / pageSize) * pageSize);
            } else {
                iMax = Math.max(0, iIntValue - (iB / 2));
            }
            i = iMax;
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(iB));
    }

    public final int m(int pageSize, p0.a<Integer> params, int totalCount) {
        return Math.max(0, Math.min(((((totalCount - ((Number) r0.d()).intValue()) + pageSize) - 1) / pageSize) * pageSize, (((Number) l(pageSize, params).c()).intValue() / pageSize) * pageSize));
    }

    public final int n(p0.a<Integer> params, int initialLoadPosition, int totalCount) {
        return Math.min(totalCount - initialLoadPosition, params.b());
    }

    public final Integer o(int startIndex, List<MediaStoreData> items) {
        int size = startIndex + items.size();
        if (size >= this.totalCount || items.isEmpty()) {
            return null;
        }
        return Integer.valueOf(size);
    }

    public final Integer p(int startIndex) {
        if (startIndex == 0) {
            return null;
        }
        return Integer.valueOf(startIndex);
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer e(q0<Integer, MediaStoreData> state) {
        Intrinsics.j(state, "state");
        Integer numD = state.d();
        if (numD != null) {
            return this.hasCamera ? Integer.valueOf(numD.intValue() + 1) : numD;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(androidx.paging.p0.a<java.lang.Integer> r12, kotlin.coroutines.Continuation<? super androidx.paging.p0.b<java.lang.Integer, zq.MediaStoreData>> r13) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xq.C3312a.r(androidx.paging.p0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(androidx.paging.p0.a<java.lang.Integer> r10, kotlin.coroutines.Continuation<? super androidx.paging.p0.b<java.lang.Integer, zq.MediaStoreData>> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof xq.C3312a.b
            if (r0 == 0) goto L14
            r0 = r11
            xq.a$b r0 = (xq.C3312a.b) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.G = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            xq.a$b r0 = new xq.a$b
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r7.E
            java.lang.Object r0 = rx0.a.f()
            int r1 = r7.G
            r2 = 1
            if (r1 == 0) goto L3d
            if (r1 != r2) goto L35
            int r9 = r7.D
            java.lang.Object r10 = r7.C
            xq.a r10 = (xq.C3312a) r10
            kotlin.ResultKt.b(r11)
            r8 = r11
            r11 = r9
            r9 = r10
            r10 = r8
            goto L7b
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.b(r11)
            java.lang.Object r11 = r10.a()
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L4d
            int r11 = r11.intValue()
            goto L4e
        L4d:
            r11 = 0
        L4e:
            int r1 = r9.pageSize
            boolean r3 = r10 instanceof androidx.paging.p0.a.c
            if (r3 == 0) goto L59
            int r1 = java.lang.Math.min(r1, r11)
            int r11 = r11 - r1
        L59:
            yq.a r1 = r9.mediaStoreDataSource
            r4 = r2
            long r2 = r9.bucketId
            r5 = r4
            java.util.List<vq.a> r4 = r9.acceptedTypes
            int r10 = r10.b()
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.d(r10)
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r11)
            r7.C = r9
            r7.D = r11
            r7.G = r5
            r5 = r10
            java.lang.Object r10 = r1.j(r2, r4, r5, r6, r7)
            if (r10 != r0) goto L7b
            return r0
        L7b:
            java.util.List r10 = (java.util.List) r10
            androidx.paging.p0$b$c r0 = new androidx.paging.p0$b$c
            java.lang.Integer r1 = r9.p(r11)
            java.lang.Integer r9 = r9.o(r11, r10)
            r0.<init>(r10, r1, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xq.C3312a.s(androidx.paging.p0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
