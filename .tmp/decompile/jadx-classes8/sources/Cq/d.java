package Cq;

import Bq.MediaBucket;
import Kp.l;
import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C0533a;

/* JADX INFO: compiled from: GetMediaBucketUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086B¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010 \u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a¨\u0006!"}, d2 = {"LCq/d;", "", "LAq/a;", "bucketRepository", "<init>", "(LAq/a;)V", "", "Lvq/a;", "acceptedTypes", "LBq/a;", "j", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "()V", "a", "LAq/a;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "b", "Ljava/lang/ref/WeakReference;", "_context", "c", "Lkotlin/Lazy;", "g", "()LBq/a;", "allBucket", "d", "i", "videoBucket", "h", "favoriteBucket", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final C0533a bucketRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final WeakReference<Context> _context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy allBucket;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy videoBucket;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy favoriteBucket;

    /* JADX INFO: compiled from: GetMediaBucketUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.domain.usecase.GetMediaBucketUseCase", f = "GetMediaBucketUseCase.kt", l = {60, 68, 84}, m = "invoke")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return d.this.j(null, this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        C0533a c0533a = null;
        this(c0533a, 1, c0533a);
    }

    public static final MediaBucket d(d dVar) {
        String string;
        Context context = dVar._context.get();
        if (context == null || (string = context.getString(l.h)) == null) {
            string = "";
        }
        return new MediaBucket(string, Long.MIN_VALUE, 0L, 4, null);
    }

    public static final MediaBucket f(d dVar) {
        String string;
        Context context = dVar._context.get();
        if (context == null || (string = context.getString(l.i)) == null) {
            string = "";
        }
        return new MediaBucket(string, -9223372036854775806L, 0L, 4, null);
    }

    public static final MediaBucket k(d dVar) {
        String string;
        Context context = dVar._context.get();
        if (context == null || (string = context.getString(l.j)) == null) {
            string = "";
        }
        return new MediaBucket(string, -9223372036854775807L, 0L, 4, null);
    }

    public final void e() {
        this.bucketRepository.c();
        this._context.clear();
    }

    public final MediaBucket g() {
        return (MediaBucket) this.allBucket.getValue();
    }

    public final MediaBucket h() {
        return (MediaBucket) this.favoriteBucket.getValue();
    }

    public final MediaBucket i() {
        return (MediaBucket) this.videoBucket.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #2 {all -> 0x0078, blocks: (B:45:0x00e7, B:47:0x00ef, B:26:0x0074, B:35:0x0093, B:36:0x00a9, B:38:0x00af, B:39:0x00bb, B:41:0x00ce), top: B:88:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0118 A[Catch: all -> 0x012f, TryCatch #3 {all -> 0x012f, blocks: (B:73:0x018b, B:75:0x0193, B:76:0x019b, B:51:0x0106, B:52:0x0112, B:54:0x0118, B:56:0x012b, B:59:0x0134, B:61:0x013a, B:62:0x0147, B:64:0x014d, B:65:0x0157, B:67:0x015d, B:31:0x007e), top: B:90:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013a A[Catch: all -> 0x012f, TryCatch #3 {all -> 0x012f, blocks: (B:73:0x018b, B:75:0x0193, B:76:0x019b, B:51:0x0106, B:52:0x0112, B:54:0x0118, B:56:0x012b, B:59:0x0134, B:61:0x013a, B:62:0x0147, B:64:0x014d, B:65:0x0157, B:67:0x015d, B:31:0x007e), top: B:90:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015d A[Catch: all -> 0x012f, TRY_LEAVE, TryCatch #3 {all -> 0x012f, blocks: (B:73:0x018b, B:75:0x0193, B:76:0x019b, B:51:0x0106, B:52:0x0112, B:54:0x0118, B:56:0x012b, B:59:0x0134, B:61:0x013a, B:62:0x0147, B:64:0x014d, B:65:0x0157, B:67:0x015d, B:31:0x007e), top: B:90:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0193 A[Catch: all -> 0x012f, TryCatch #3 {all -> 0x012f, blocks: (B:73:0x018b, B:75:0x0193, B:76:0x019b, B:51:0x0106, B:52:0x0112, B:54:0x0118, B:56:0x012b, B:59:0x0134, B:61:0x013a, B:62:0x0147, B:64:0x014d, B:65:0x0157, B:67:0x015d, B:31:0x007e), top: B:90:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.util.List<? extends vq.EnumC3303a> r14, kotlin.coroutines.Continuation<? super java.util.List<Bq.MediaBucket>> r15) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Cq.d.j(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public d(C0533a c0533a) {
        Intrinsics.j(c0533a, "bucketRepository");
        this.bucketRepository = c0533a;
        this._context = new WeakReference<>(Kp.c.b(Kp.b.a));
        this.allBucket = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cq.a
            public final Object invoke() {
                return d.d(this.C);
            }
        });
        this.videoBucket = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cq.b
            public final Object invoke() {
                return d.k(this.C);
            }
        });
        this.favoriteBucket = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cq.c
            public final Object invoke() {
                return d.f(this.C);
            }
        });
    }

    public /* synthetic */ d(C0533a c0533a, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0533a(null, 1, null) : c0533a);
    }
}
