package ry0;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import com.kakao.talk.core.exception.NonCrashLogException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import vq.C3307e;
import vq.EnumC3303a;
import vq.EnumC3305c;
import zq.MediaStoreData;

/* JADX INFO: renamed from: yq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStoreDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JD\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\u001b\u0010\u0012J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001e\u0010\u001dJh\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b(\u0010)Je\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010 \u001a\u00020\u001f2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020#0%2\b\u0010$\u001a\u0004\u0018\u00010#2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b,\u0010-R\"\u00102\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00020\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lyq/a;", "", "Landroid/content/ContentResolver;", "contentResolver", "<init>", "(Landroid/content/ContentResolver;)V", "", "bucketId", "", "Lvq/a;", "acceptedTypes", "", "limit", "offset", "Lzq/a;", "j", "(JLjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LBq/d;", "item", "", "g", "(LBq/d;)Z", "", "e", "()V", "h", "i", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "Landroid/net/Uri;", "uri", "Lvq/c;", "column", "", "selection", "", "selectionArgs", "sortOrder", "m", "(Landroid/net/Uri;Lvq/c;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "projection", "Landroid/database/Cursor;", "l", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/database/Cursor;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "a", "Ljava/lang/ref/WeakReference;", "_contentResolver", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3336a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WeakReference<ContentResolver> _contentResolver;

    /* JADX INFO: renamed from: yq.a$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: MediaStoreDataSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.data.datasource.MediaStoreDataSource$getMediaCount$2", f = "MediaStoreDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Integer>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ Ref.IntRef E;
        public final /* synthetic */ C3336a F;
        public final /* synthetic */ long G;
        public final /* synthetic */ List<EnumC3303a> H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public M(Ref.IntRef intRef, C3336a c3336a, long j, List<? extends EnumC3303a> list, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = intRef;
            this.F = c3336a;
            this.G = j;
            this.H = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m = new M(this.E, this.F, this.G, this.H, continuation);
            m.D = obj;
            return m;
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C3336a c3336a = this.F;
            Ref.IntRef intRef = this.E;
            long j = this.G;
            List<EnumC3303a> list = this.H;
            try {
                Result.Companion companion = Result.D;
                ContentResolver contentResolver = (ContentResolver) c3336a._contentResolver.get();
                if (contentResolver == null) {
                    return Boxing.d(intRef.C);
                }
                C3307e c3307e = C3307e.a;
                Pair<String, String[]> pairB = c3307e.b(j, list);
                Cursor cursorQuery = contentResolver.query(c3307e.e(), new String[]{"COUNT(_id)"}, (String) pairB.g(), (String[]) pairB.h(), "date_modified DESC");
                if (cursorQuery != null) {
                    try {
                        cursorQuery.moveToFirst();
                        intRef.C = cursorQuery.getInt(0);
                        Unit unit = Unit.a;
                        CloseableKt.a(cursorQuery, (Throwable) null);
                    } finally {
                    }
                }
                return Boxing.d(intRef.C);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Object objB = Result.b(ResultKt.a(th));
                return Result.g(objB) ? Boxing.d(this.E.C) : objB;
            }
        }

        public final Object invoke(ry0.M m, Continuation<? super Integer> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: yq.a$b */
    /* JADX INFO: compiled from: MediaStoreDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.data.datasource.MediaStoreDataSource", f = "MediaStoreDataSource.kt", l = {77, 81, 86, 88, 89}, m = "loadAllMedias")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public long F;
        public /* synthetic */ Object G;
        public int I;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C3336a.this.h(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: yq.a$c */
    /* JADX INFO: compiled from: MediaStoreDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.data.datasource.MediaStoreDataSource", f = "MediaStoreDataSource.kt", l = {109}, m = "loadImages")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C3336a.this.i(0L, this);
        }
    }

    /* JADX INFO: renamed from: yq.a$d */
    /* JADX INFO: compiled from: MediaStoreDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.data.datasource.MediaStoreDataSource", f = "MediaStoreDataSource.kt", l = {55, 66}, m = "loadMediasByOffset")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return C3336a.this.j(0L, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: yq.a$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStoreDataSource.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "Lzq/a;", "<anonymous>", "(Lry0/M;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.data.datasource.MediaStoreDataSource$queryMedias$2", f = "MediaStoreDataSource.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3337e extends SuspendLambda implements Function2<ry0.M, Continuation<? super List<MediaStoreData>>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ Uri F;
        public final /* synthetic */ String G;
        public final /* synthetic */ String[] H;
        public final /* synthetic */ String I;
        public final /* synthetic */ Integer J;
        public final /* synthetic */ Integer K;
        public final /* synthetic */ EnumC3305c L;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3337e(Uri uri, String str, String[] strArr, String str2, Integer num, Integer num2, EnumC3305c enumC3305c, Continuation<? super C3337e> continuation) {
            super(2, continuation);
            this.F = uri;
            this.G = str;
            this.H = strArr;
            this.I = str2;
            this.J = num;
            this.K = num2;
            this.L = enumC3305c;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C3337e c3337e = C3336a.this.new C3337e(this.F, this.G, this.H, this.I, this.J, this.K, this.L, continuation);
            c3337e.D = obj;
            return c3337e;
        }

        public final Object invokeSuspend(Object obj) {
            Object objB;
            Uri uri;
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            EnumC3305c enumC3305c = this.L;
            arrayList2.add(enumC3305c.getId());
            if (C3307e.a.d()) {
                arrayList2.add(enumC3305c.getData());
            }
            arrayList2.add(enumC3305c.getDisplayName());
            arrayList2.add(enumC3305c.getBucketDisplayName());
            arrayList2.add(enumC3305c.getDateModified());
            arrayList2.add(enumC3305c.getSize());
            arrayList2.add(enumC3305c.getMimeType());
            arrayList2.add(enumC3305c.getMediaType());
            String duration = enumC3305c.getDuration();
            if (duration != null) {
                Boxing.a(arrayList2.add(duration));
            }
            String isFavorite = enumC3305c.getIsFavorite();
            if (isFavorite != null && i50.b.a.b()) {
                arrayList2.add(isFavorite);
            }
            Cursor cursorL = C3336a.this.l(this.F, (String[]) arrayList2.toArray(new String[0]), this.G, this.H, this.I, this.J, this.K);
            if (cursorL != null) {
                EnumC3305c enumC3305c2 = this.L;
                while (cursorL.moveToNext()) {
                    try {
                        try {
                            Result.Companion companion = Result.D;
                            int columnIndex = cursorL.getColumnIndex(enumC3305c2.getId());
                            C3307e c3307e = C3307e.a;
                            int columnIndex2 = c3307e.d() ? cursorL.getColumnIndex(enumC3305c2.getData()) : -1;
                            int columnIndex3 = cursorL.getColumnIndex(enumC3305c2.getDisplayName());
                            int columnIndex4 = cursorL.getColumnIndex(enumC3305c2.getBucketDisplayName());
                            int columnIndex5 = cursorL.getColumnIndex(enumC3305c2.getMediaType());
                            int columnIndex6 = cursorL.getColumnIndex(enumC3305c2.getDateModified());
                            int columnIndex7 = cursorL.getColumnIndex(enumC3305c2.getDuration());
                            int columnIndex8 = cursorL.getColumnIndex(enumC3305c2.getSize());
                            int columnIndex9 = cursorL.getColumnIndex(enumC3305c2.getMimeType());
                            Long lE = cursorL.isNull(columnIndex) ? null : Boxing.e(cursorL.getLong(columnIndex));
                            long jLongValue = lE != null ? lE.longValue() : 0L;
                            String string = cursorL.isNull(columnIndex3) ? null : cursorL.getString(columnIndex3);
                            if (string == null) {
                                string = "";
                            }
                            String string2 = cursorL.isNull(columnIndex4) ? null : cursorL.getString(columnIndex4);
                            if (string2 == null) {
                                string2 = "";
                            }
                            String string3 = c3307e.d() ? cursorL.isNull(columnIndex2) ? null : cursorL.getString(columnIndex2) : "not_required";
                            int i = cursorL.getInt(columnIndex5);
                            int i2 = 3;
                            if (i == 3) {
                                uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                            } else {
                                uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                                i2 = 1;
                            }
                            Long lE2 = cursorL.isNull(columnIndex6) ? null : Boxing.e(cursorL.getLong(columnIndex6));
                            long jLongValue2 = lE2 != null ? lE2.longValue() : 0L;
                            Integer numD = cursorL.isNull(columnIndex7) ? null : Boxing.d(cursorL.getInt(columnIndex7));
                            Integer numD2 = numD != null ? Boxing.d(numD.intValue() / 1000) : null;
                            Long lE3 = cursorL.isNull(columnIndex8) ? null : Boxing.e(cursorL.getLong(columnIndex8));
                            long jLongValue3 = lE3 != null ? lE3.longValue() : 0L;
                            String string4 = cursorL.isNull(columnIndex9) ? null : cursorL.getString(columnIndex9);
                            String str = string4 != null ? string4 : "";
                            int i3 = i2;
                            String str2 = string3;
                            String string5 = Uri.withAppendedPath(uri, String.valueOf(jLongValue)).toString();
                            Intrinsics.i(string5, "toString(...)");
                            objB = Result.b(new MediaStoreData(jLongValue, string5, str2, string, string2, i3, jLongValue2, numD2, jLongValue3, str));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.D;
                            objB = Result.b(ResultKt.a(th));
                        }
                        Throwable thE = Result.e(objB);
                        if (thE != null) {
                            InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException(thE), null, 2, null);
                            objB = new MediaStoreData();
                        }
                        arrayList.add((MediaStoreData) objB);
                    } finally {
                    }
                }
                Unit unit = Unit.a;
                CloseableKt.a(cursorL, (Throwable) null);
            }
            return arrayList;
        }

        public final Object invoke(ry0.M m, Continuation<? super List<MediaStoreData>> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3336a() {
        ContentResolver contentResolver = null;
        this(contentResolver, 1, contentResolver);
    }

    public static /* synthetic */ Object n(C3336a c3336a, Uri uri, EnumC3305c enumC3305c, String str, String[] strArr, String str2, Integer num, Integer num2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            strArr = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            num = null;
        }
        if ((i & 64) != 0) {
            num2 = null;
        }
        return c3336a.m(uri, enumC3305c, str, strArr, str2, num, num2, continuation);
    }

    public final void e() {
        this._contentResolver.clear();
    }

    public final Object f(long j, List<? extends EnumC3303a> list, Continuation<? super Integer> continuation) {
        return i.g(d0.b(), new M(new Ref.IntRef(), this, j, list, null), continuation);
    }

    public final boolean g(Bq.d item) throws IOException {
        Object objB;
        Object objB2;
        Intrinsics.j(item, "item");
        if (!C3307e.a.d()) {
            try {
                Result.Companion companion = Result.D;
                ContentResolver contentResolver = this._contentResolver.get();
                inputStreamOpenInputStream = contentResolver != null ? contentResolver.openInputStream(Uri.parse(item.getUri())) : null;
                objB = Result.b(Boolean.TRUE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Boolean bool = Boolean.FALSE;
            if (Result.g(objB)) {
                objB = bool;
            }
            Boolean bool2 = (Boolean) objB;
            bool2.getClass();
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return bool2.booleanValue();
        }
        try {
            Result.Companion companion3 = Result.D;
            String path = item.getPath();
            if (path != null) {
                FileInputStream fileInputStream = new FileInputStream(new File(path));
                try {
                    try {
                        Unit unit = Unit.a;
                        CloseableKt.a(fileInputStream, (Throwable) null);
                        inputStreamOpenInputStream = fileInputStream;
                    } finally {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamOpenInputStream = fileInputStream;
                    Result.Companion companion4 = Result.D;
                    objB2 = Result.b(ResultKt.a(th));
                }
            }
            objB2 = Result.b(Boolean.TRUE);
        } catch (Throwable th3) {
            th = th3;
        }
        Boolean bool3 = Boolean.FALSE;
        if (Result.g(objB2)) {
            objB2 = bool3;
        }
        Boolean bool4 = (Boolean) objB2;
        bool4.getClass();
        if (inputStreamOpenInputStream != null) {
            inputStreamOpenInputStream.close();
        }
        return bool4.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(long r9, java.util.List<? extends vq.EnumC3303a> r11, kotlin.coroutines.Continuation<? super java.util.List<zq.MediaStoreData>> r12) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3336a.h(long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(long r13, kotlin.coroutines.Continuation<? super java.util.List<zq.MediaStoreData>> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof ry0.C3336a.c
            if (r0 == 0) goto L14
            r0 = r15
            yq.a$c r0 = (ry0.C3336a.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            yq.a$c r0 = new yq.a$c
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r9.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r9.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r15)     // Catch: java.lang.Throwable -> L80
            goto L79
        L2b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L33:
            kotlin.ResultKt.b(r15)
            r15 = r2
            android.net.Uri r2 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            r3 = -9223372036854775808
            int r1 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r1 == 0) goto L4e
            java.lang.String r13 = java.lang.String.valueOf(r13)
            java.lang.String[] r13 = new java.lang.String[]{r13}
            java.lang.String r14 = "bucket_id = ?"
            kotlin.Pair r13 = kotlin.TuplesKt.a(r14, r13)
            goto L53
        L4e:
            r13 = 0
            kotlin.Pair r13 = kotlin.TuplesKt.a(r13, r13)
        L53:
            java.lang.Object r14 = r13.c()
            r4 = r14
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r13 = r13.d()
            r5 = r13
            java.lang.String[] r5 = (java.lang.String[]) r5
            kotlin.Result$Companion r13 = kotlin.Result.D     // Catch: java.lang.Throwable -> L80
            kotlin.jvm.internal.Intrinsics.g(r2)     // Catch: java.lang.Throwable -> L80
            vq.c r3 = vq.EnumC3305c.IMAGE     // Catch: java.lang.Throwable -> L80
            java.lang.String r6 = "date_modified DESC"
            r9.E = r15     // Catch: java.lang.Throwable -> L80
            r7 = 0
            r8 = 0
            r10 = 96
            r11 = 0
            r1 = r12
            java.lang.Object r15 = n(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L80
            if (r15 != r0) goto L79
            return r0
        L79:
            java.util.List r15 = (java.util.List) r15     // Catch: java.lang.Throwable -> L80
            java.lang.Object r12 = kotlin.Result.b(r15)     // Catch: java.lang.Throwable -> L80
            goto L8c
        L80:
            r0 = move-exception
            r12 = r0
            kotlin.Result$Companion r13 = kotlin.Result.D
            java.lang.Object r12 = kotlin.ResultKt.a(r12)
            java.lang.Object r12 = kotlin.Result.b(r12)
        L8c:
            java.util.List r13 = kotlin.collections.CollectionsKt.emptyList()
            boolean r14 = kotlin.Result.g(r12)
            if (r14 == 0) goto L97
            r12 = r13
        L97:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3336a.i(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(1:(3:13|48|49)(2:14|15))(4:16|50|17|18))(8:22|54|23|(1:31)(1:32)|26|33|(1:36)|47)|52|37|42|(1:56)(1:45)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0109, code lost:
    
        if (r0 == r13) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(long r16, java.util.List<? extends vq.EnumC3303a> r18, java.lang.Integer r19, java.lang.Integer r20, kotlin.coroutines.Continuation<? super java.util.List<zq.MediaStoreData>> r21) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3336a.j(long, java.util.List, java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object k(long j, Continuation<? super List<MediaStoreData>> continuation) {
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Pair pairA = j != Long.MIN_VALUE ? TuplesKt.a("bucket_id = ?", new String[]{String.valueOf(j)}) : TuplesKt.a((Object) null, (Object) null);
        String str = (String) pairA.c();
        String[] strArr = (String[]) pairA.d();
        Intrinsics.g(uri);
        return n(this, uri, EnumC3305c.VIDEO, str, strArr, "date_modified DESC", null, null, continuation, 96, null);
    }

    public final Cursor l(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, Integer limit, Integer offset) {
        ContentResolver contentResolver = this._contentResolver.get();
        if (contentResolver == null) {
            return null;
        }
        if (!i50.b.a.b()) {
            return contentResolver.query(uri, projection, selection, selectionArgs, sortOrder);
        }
        Bundle bundle = new Bundle();
        if (selection != null) {
            bundle.putString("android:query-arg-sql-selection", selection);
            bundle.putStringArray("android:query-arg-sql-selection-args", selectionArgs);
        }
        if (sortOrder != null) {
            bundle.putString("android:query-arg-sql-sort-order", sortOrder);
        }
        if (limit != null && offset != null) {
            bundle.putInt("android:query-arg-limit", limit.intValue());
            bundle.putInt("android:query-arg-offset", offset.intValue());
        }
        return contentResolver.query(uri, projection, bundle, null);
    }

    public final Object m(Uri uri, EnumC3305c enumC3305c, String str, String[] strArr, String str2, Integer num, Integer num2, Continuation<? super List<MediaStoreData>> continuation) {
        return i.g(d0.b(), new C3337e(uri, str, strArr, str2, num, num2, enumC3305c, null), continuation);
    }

    public C3336a(ContentResolver contentResolver) {
        Intrinsics.j(contentResolver, "contentResolver");
        this._contentResolver = new WeakReference<>(contentResolver);
    }

    public /* synthetic */ C3336a(ContentResolver contentResolver, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Kp.c.b(Kp.b.a).getContentResolver() : contentResolver);
    }
}
