package ry0;

import Bq.MediaBucket;
import Kp.b;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.kakao.talk.core.exception.NonCrashLogException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.d0;
import ry0.i;
import vq.C3304b;
import vq.C3307e;
import vq.EnumC3303a;

/* JADX INFO: renamed from: Aq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaBucketRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0087@¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0013\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015JJ\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\t0\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001aH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ8\u0010!\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001aH\u0082@¢\u0006\u0004\b!\u0010\"R\"\u0010'\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00020\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"LAq/a;", "", "Landroid/content/ContentResolver;", "contentResolver", "<init>", "(Landroid/content/ContentResolver;)V", "", "Lvq/a;", "acceptedTypes", "LBq/a;", "h", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "()V", "type", "i", "(Lvq/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "contentUri", "", "selection", "", "selectionArgs", "", "", "j", "(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uri", "d", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "a", "Ljava/lang/ref/WeakReference;", "_contentResolver", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0533a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WeakReference<ContentResolver> _contentResolver;

    /* JADX INFO: renamed from: Aq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaBucketRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0003a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC3303a.values().length];
            try {
                iArr[EnumC3303a.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3303a.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: Aq.a$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: MediaBucketRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.data.repository.MediaBucketRepository$computeCount$2", f = "MediaBucketRepository.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Integer>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ Ref.IntRef F;
        public final /* synthetic */ Uri G;
        public final /* synthetic */ String H;
        public final /* synthetic */ String[] I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Ref.IntRef intRef, Uri uri, String str, String[] strArr, Continuation<? super M> continuation) {
            super(2, continuation);
            this.F = intRef;
            this.G = uri;
            this.H = str;
            this.I = strArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m = C0533a.this.new M(this.F, this.G, this.H, this.I, continuation);
            m.D = obj;
            return m;
        }

        public final Object invokeSuspend(Object obj) {
            Object objB;
            Cursor cursorQuery;
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C0533a c0533a = C0533a.this;
            Ref.IntRef intRef = this.F;
            Uri uri = this.G;
            String str = this.H;
            String[] strArr = this.I;
            try {
                Result.Companion companion = Result.D;
                ContentResolver contentResolver = (ContentResolver) c0533a._contentResolver.get();
                if (contentResolver != null && (cursorQuery = contentResolver.query(uri, new String[]{"COUNT(_id)"}, str, strArr, null)) != null) {
                    try {
                        cursorQuery.moveToFirst();
                        intRef.C = cursorQuery.getInt(0);
                        Unit unit = Unit.a;
                        CloseableKt.a(cursorQuery, (Throwable) null);
                    } finally {
                    }
                }
                int i = intRef.C;
                objB = Result.b(Boxing.d(i));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Ref.IntRef intRef2 = this.F;
            Throwable thE = Result.e(objB);
            if (thE == null) {
                return objB;
            }
            InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException(thE), null, 2, null);
            return Boxing.d(intRef2.C);
        }

        public final Object invoke(ry0.M m, Continuation<? super Integer> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Aq.a$c */
    /* JADX INFO: compiled from: MediaBucketRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.data.repository.MediaBucketRepository", f = "MediaBucketRepository.kt", l = {37, 48, 52}, m = "loadBuckets")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C0533a.this.h(null, this);
        }
    }

    /* JADX INFO: renamed from: Aq.a$d */
    /* JADX INFO: compiled from: MediaBucketRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.data.repository.MediaBucketRepository", f = "MediaBucketRepository.kt", l = {65}, m = "loadBucketsByType")
    public static final class d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C0533a.this.i(null, this);
        }
    }

    /* JADX INFO: renamed from: Aq.a$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaBucketRepository.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lry0/M;", "", "", "LBq/a;", "<anonymous>", "(Lry0/M;)Ljava/util/Map;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.data.repository.MediaBucketRepository$queryBuckets$2", f = "MediaBucketRepository.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0534e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Map<Long, MediaBucket>>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ ContentResolver E;
        public final /* synthetic */ Uri F;
        public final /* synthetic */ String G;
        public final /* synthetic */ String[] H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0534e(ContentResolver contentResolver, Uri uri, String str, String[] strArr, Continuation<? super C0534e> continuation) {
            super(2, continuation);
            this.E = contentResolver;
            this.F = uri;
            this.G = str;
            this.H = strArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0534e c0534e = new C0534e(this.E, this.F, this.G, this.H, continuation);
            c0534e.D = obj;
            return c0534e;
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Cursor cursorQuery = this.E.query(this.F, new String[]{"bucket_id", "bucket_display_name"}, this.G, this.H, null);
            if (cursorQuery == null) {
                return linkedHashMap;
            }
            try {
                int columnIndex = cursorQuery.getColumnIndex("bucket_id");
                int columnIndex2 = cursorQuery.getColumnIndex("bucket_display_name");
                while (true) {
                    if (!cursorQuery.moveToNext()) {
                        Unit unit = Unit.a;
                        CloseableKt.a(cursorQuery, (Throwable) null);
                        return linkedHashMap;
                    }
                    long j = cursorQuery.getLong(columnIndex);
                    String string = cursorQuery.isNull(columnIndex2) ? null : cursorQuery.getString(columnIndex2);
                    if (string != null) {
                        MediaBucket mediaBucket = (MediaBucket) linkedHashMap.get(Boxing.e(j));
                        if (mediaBucket != null) {
                            long count = mediaBucket.getCount();
                            mediaBucket.e(1 + count);
                            Boxing.e(count);
                        } else {
                            linkedHashMap.put(Boxing.e(j), new MediaBucket(string, j, 1L));
                        }
                    }
                }
            } finally {
            }
        }

        public final Object invoke(ry0.M m, Continuation<? super Map<Long, MediaBucket>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0533a() {
        ContentResolver contentResolver = null;
        this(contentResolver, 1, contentResolver);
    }

    public static /* synthetic */ Object e(C0533a c0533a, Uri uri, String str, String[] strArr, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = C3307e.a.e();
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            strArr = null;
        }
        return c0533a.d(uri, str, strArr, continuation);
    }

    public static /* synthetic */ Object k(C0533a c0533a, ContentResolver contentResolver, Uri uri, String str, String[] strArr, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            strArr = null;
        }
        return c0533a.j(contentResolver, uri, str, strArr, continuation);
    }

    public final void c() {
        this._contentResolver.clear();
    }

    public final Object d(Uri uri, String str, String[] strArr, Continuation<? super Integer> continuation) {
        return i.g(d0.b(), new M(new Ref.IntRef(), uri, str, strArr, null), continuation);
    }

    public final Object f(List<? extends EnumC3303a> list, Continuation<? super Integer> continuation) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (C3304b.c(list)) {
            sb.append("media_type=? AND ");
            arrayList.add("1");
        } else if (C3304b.d(list)) {
            sb.append("media_type=? AND ");
            arrayList.add("3");
        }
        sb.append("is_favorite=?");
        arrayList.add("1");
        return e(this, null, sb.toString(), (String[]) arrayList.toArray(new String[0]), continuation, 1, null);
    }

    public final Object g(Continuation<? super Integer> continuation) {
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.i(uri, "EXTERNAL_CONTENT_URI");
        return e(this, uri, null, null, continuation, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.util.List<? extends vq.EnumC3303a> r12, kotlin.coroutines.Continuation<? super java.util.List<Bq.MediaBucket>> r13) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0533a.h(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(vq.EnumC3303a r10, kotlin.coroutines.Continuation<? super java.util.List<Bq.MediaBucket>> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof ry0.C0533a.d
            if (r0 == 0) goto L14
            r0 = r11
            Aq.a$d r0 = (ry0.C0533a.d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            Aq.a$d r0 = new Aq.a$d
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r11)     // Catch: java.lang.Throwable -> L85
            goto L74
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            kotlin.ResultKt.b(r11)
            kotlin.Result$Companion r11 = kotlin.Result.D     // Catch: java.lang.Throwable -> L85
            java.lang.ref.WeakReference<android.content.ContentResolver> r11 = r9._contentResolver     // Catch: java.lang.Throwable -> L85
            java.lang.Object r11 = r11.get()     // Catch: java.lang.Throwable -> L85
            android.content.ContentResolver r11 = (android.content.ContentResolver) r11     // Catch: java.lang.Throwable -> L85
            if (r11 != 0) goto L47
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L85
            return r9
        L47:
            int[] r1 = ry0.C0533a.C0003a.a     // Catch: java.lang.Throwable -> L85
            int r10 = r10.ordinal()     // Catch: java.lang.Throwable -> L85
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L85
            if (r10 == r2) goto L5e
            r1 = 2
            if (r10 != r1) goto L58
            android.net.Uri r10 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L85
        L56:
            r3 = r10
            goto L61
        L58:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L85
            r9.<init>()     // Catch: java.lang.Throwable -> L85
            throw r9     // Catch: java.lang.Throwable -> L85
        L5e:
            android.net.Uri r10 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L85
            goto L56
        L61:
            kotlin.jvm.internal.Intrinsics.g(r3)     // Catch: java.lang.Throwable -> L85
            r6.E = r2     // Catch: java.lang.Throwable -> L85
            r4 = 0
            r5 = 0
            r7 = 12
            r8 = 0
            r1 = r9
            r2 = r11
            java.lang.Object r11 = k(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L85
            if (r11 != r0) goto L74
            return r0
        L74:
            java.util.Map r11 = (java.util.Map) r11     // Catch: java.lang.Throwable -> L85
            java.util.Collection r9 = r11.values()     // Catch: java.lang.Throwable -> L85
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch: java.lang.Throwable -> L85
            java.util.List r9 = kotlin.collections.CollectionsKt.toList(r9)     // Catch: java.lang.Throwable -> L85
            java.lang.Object r9 = kotlin.Result.b(r9)     // Catch: java.lang.Throwable -> L85
            goto L91
        L85:
            r0 = move-exception
            r9 = r0
            kotlin.Result$Companion r10 = kotlin.Result.D
            java.lang.Object r9 = kotlin.ResultKt.a(r9)
            java.lang.Object r9 = kotlin.Result.b(r9)
        L91:
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            boolean r11 = kotlin.Result.g(r9)
            if (r11 == 0) goto L9c
            r9 = r10
        L9c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0533a.i(vq.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object j(ContentResolver contentResolver, Uri uri, String str, String[] strArr, Continuation<? super Map<Long, MediaBucket>> continuation) {
        return i.g(d0.b(), new C0534e(contentResolver, uri, str, strArr, null), continuation);
    }

    public C0533a(ContentResolver contentResolver) {
        Intrinsics.j(contentResolver, "contentResolver");
        this._contentResolver = new WeakReference<>(contentResolver);
    }

    public /* synthetic */ C0533a(ContentResolver contentResolver, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Kp.c.b(b.a).getContentResolver() : contentResolver);
    }
}
