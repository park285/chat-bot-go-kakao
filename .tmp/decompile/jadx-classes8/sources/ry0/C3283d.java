package ry0;

import Kp.b;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.format.DateFormat;
import android.util.Size;
import android.webkit.MimeTypeMap;
import com.kakao.talk.core.media.MediaExportException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.Duration;
import rx0.a;
import ry0.C1064B;
import ry0.N;
import ry0.O;
import ry0.d0;

/* JADX INFO: renamed from: uq.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001@B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJK\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062*\b\u0002\u0010\u000f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015JQ\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122*\b\u0002\u0010\u000f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJB\u0010&\u001a\u0004\u0018\u00010\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000e\u0018\u00010$H\u0082@¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J(\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0082@¢\u0006\u0004\b0\u00101JB\u00104\u001a\u0004\u0018\u00010\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u00102\u001a\u00020/2\u0006\u00103\u001a\u00020\t2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000e\u0018\u00010$H\u0082@¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020(2\u0006\u00102\u001a\u00020/2\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108J2\u0010:\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u00109\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\b:\u0010;J(\u0010>\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b>\u0010?¨\u0006A"}, d2 = {"Luq/d;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "path", "Lkotlin/Result;", "", "s", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onComplete", "q", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "", "paths", "n", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "Landroid/net/Uri;", "uri", "Landroid/util/Size;", "size", "Landroid/graphics/Bitmap;", "v", "(Landroid/content/Context;Landroid/net/Uri;Landroid/util/Size;)Landroid/graphics/Bitmap;", "Landroid/content/ContentResolver;", "contentResolver", "Ljava/io/File;", "sourceFile", "targetFile", "Lkotlin/Function1;", "requestMediaScan", "p", "(Landroid/content/ContentResolver;Ljava/io/File;Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/ContentValues;", "j", "(Ljava/lang/String;)Landroid/content/ContentValues;", "sourcePath", "targetName", "Lkotlin/time/Duration;", "current", "Luq/d$a;", "w", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageInfo", "index", "k", "(Landroid/content/ContentResolver;Luq/d$a;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postfix", "i", "(Luq/d$a;Ljava/lang/String;)Landroid/content/ContentValues;", "contentUri", "h", "(Landroid/content/ContentResolver;Ljava/io/File;Ljava/io/File;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isVideo", "u", "(Landroid/content/ContentResolver;Landroid/net/Uri;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3283d {
    public static final C3283d a = new C3283d();

    /* JADX INFO: renamed from: uq.d$a, reason: from toString */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0019\u0010\u0010¨\u0006 "}, d2 = {"Luq/d$a;", "", "Ljava/io/File;", "sourceFile", "targetFile", "Lkotlin/time/Duration;", "current", "", "mimeType", "", "degree", "<init>", "(Ljava/io/File;Ljava/io/File;JLjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/io/File;", "d", "()Ljava/io/File;", "b", "e", "c", "J", "()J", "Ljava/lang/String;", "I", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ImageInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final File sourceFile;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final File targetFile;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long current;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String mimeType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final int degree;

        public /* synthetic */ ImageInfo(File file, File file2, long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(file, file2, j, str, i);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCurrent() {
            return this.current;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getDegree() {
            return this.degree;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final File getSourceFile() {
            return this.sourceFile;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final File getTargetFile() {
            return this.targetFile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageInfo)) {
                return false;
            }
            ImageInfo imageInfo = (ImageInfo) other;
            return Intrinsics.e(this.sourceFile, imageInfo.sourceFile) && Intrinsics.e(this.targetFile, imageInfo.targetFile) && Duration.l(this.current, imageInfo.current) && Intrinsics.e(this.mimeType, imageInfo.mimeType) && this.degree == imageInfo.degree;
        }

        public int hashCode() {
            return (((((((this.sourceFile.hashCode() * 31) + this.targetFile.hashCode()) * 31) + Duration.A(this.current)) * 31) + this.mimeType.hashCode()) * 31) + Integer.hashCode(this.degree);
        }

        public String toString() {
            return "ImageInfo(sourceFile=" + this.sourceFile + ", targetFile=" + this.targetFile + ", current=" + Duration.U(this.current) + ", mimeType=" + this.mimeType + ", degree=" + this.degree + ")";
        }

        public ImageInfo(File file, File file2, long j, String str, int i) {
            Intrinsics.j(file, "sourceFile");
            Intrinsics.j(file2, "targetFile");
            Intrinsics.j(str, "mimeType");
            this.sourceFile = file;
            this.targetFile = file2;
            this.current = j;
            this.mimeType = str;
            this.degree = i;
        }
    }

    /* JADX INFO: renamed from: uq.d$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$copyToExternal$2", f = "MediaUtils.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Uri D;
        public final /* synthetic */ File E;
        public final /* synthetic */ ContentResolver F;
        public final /* synthetic */ File G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Uri uri, File file, ContentResolver contentResolver, File file2, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = uri;
            this.E = file;
            this.F = contentResolver;
            this.G = file2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            FileInputStream fileInputStream;
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Uri uri = this.D;
            if (uri == null) {
                FileOutputStream fileOutputStream = new FileOutputStream(this.E);
                try {
                    fileInputStream = new FileInputStream(this.G);
                    try {
                        ByteStreamsKt.b(fileInputStream, fileOutputStream, 0, 2, (Object) null);
                        Unit unit = Unit.a;
                        CloseableKt.a(fileInputStream, (Throwable) null);
                        CloseableKt.a(fileOutputStream, (Throwable) null);
                    } finally {
                    }
                } finally {
                }
            } else {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.F.openFileDescriptor(uri, "w");
                File file = this.G;
                try {
                    ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorOpenFileDescriptor);
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            ByteStreamsKt.b(fileInputStream, autoCloseOutputStream, 0, 2, (Object) null);
                            Unit unit2 = Unit.a;
                            CloseableKt.a(fileInputStream, (Throwable) null);
                            CloseableKt.a(autoCloseOutputStream, (Throwable) null);
                            CloseableKt.a(parcelFileDescriptorOpenFileDescriptor, (Throwable) null);
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: uq.d$c */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils", f = "MediaUtils.kt", l = {152}, m = "exportImage-0E7RQCE")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            Object objN = C3283d.this.n(null, null, this);
            return objN == a.f() ? objN : Result.a(objN);
        }
    }

    /* JADX INFO: renamed from: uq.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Result;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$exportImage$2$1", f = "MediaUtils.kt", l = {}, m = "invokeSuspend")
    public static final class C0501d extends SuspendLambda implements Function2<Result<? extends Integer>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ Continuation<Result<Integer>> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0501d(Continuation<? super Result<Integer>> continuation, Continuation<? super C0501d> continuation2) {
            super(2, continuation2);
            this.E = continuation;
        }

        public final Object a(Object obj, Continuation<? super Unit> continuation) {
            return create(Result.a(obj), continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0501d c0501d = new C0501d(this.E, continuation);
            c0501d.D = obj;
            return c0501d;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Result) obj).j(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            this.E.resumeWith(Result.b(Result.a(((Result) this.D).j())));
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: uq.d$e */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Result;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$exportImage$3", f = "MediaUtils.kt", l = {}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<Result<? extends Integer>, Continuation<? super Unit>, Object> {
        public int C;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Object a(Object obj, Continuation<? super Unit> continuation) {
            return create(Result.a(obj), continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Result) obj).j(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: uq.d$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$exportImage$4", f = "MediaUtils.kt", l = {166, 181, 183, 185, 188, 190, 193}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3284f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public long C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public int I;
        public int J;
        public final /* synthetic */ List<String> K;
        public final /* synthetic */ Function2<Result<Integer>, Continuation<? super Unit>, Object> L;
        public final /* synthetic */ Context M;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3284f(List<String> list, Function2<? super Result<Integer>, ? super Continuation<? super Unit>, ? extends Object> function2, Context context, Continuation<? super C3284f> continuation) {
            super(2, continuation);
            this.K = list;
            this.L = function2;
            this.M = context;
        }

        public static final Unit b(Context context, Uri uri) {
            Intent flags = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri).setFlags(1);
            Intrinsics.i(flags, "setFlags(...)");
            context.sendBroadcast(flags);
            return Unit.a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3284f(this.K, this.L, this.M, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00ae, code lost:
        
            if (r0.invoke(r1, r19) == r6) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x01c3, code lost:
        
            if (r0.invoke(r1, r19) == r6) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x01f3, code lost:
        
            if (r1.invoke(r2, r19) != r6) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0232, code lost:
        
            if (r1.invoke(r2, r19) != r6) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0273, code lost:
        
            if (r1.invoke(r0, r19) != r6) goto L71;
         */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00ec A[Catch: Exception -> 0x0033, IOException -> 0x0036, MediaExportException -> 0x0039, TryCatch #2 {MediaExportException -> 0x0039, IOException -> 0x0036, Exception -> 0x0033, blocks: (B:9:0x002e, B:18:0x004b, B:48:0x0168, B:50:0x016e, B:52:0x0176, B:53:0x0179, B:57:0x01a1, B:21:0x0070, B:46:0x014b, B:33:0x00e6, B:35:0x00ec, B:37:0x00f4, B:38:0x00f7, B:40:0x00ff, B:42:0x0113, B:47:0x0155, B:32:0x00cd), top: B:73:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0155 A[Catch: Exception -> 0x0033, IOException -> 0x0036, MediaExportException -> 0x0039, TryCatch #2 {MediaExportException -> 0x0039, IOException -> 0x0036, Exception -> 0x0033, blocks: (B:9:0x002e, B:18:0x004b, B:48:0x0168, B:50:0x016e, B:52:0x0176, B:53:0x0179, B:57:0x01a1, B:21:0x0070, B:46:0x014b, B:33:0x00e6, B:35:0x00ec, B:37:0x00f4, B:38:0x00f7, B:40:0x00ff, B:42:0x0113, B:47:0x0155, B:32:0x00cd), top: B:73:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x016e A[Catch: Exception -> 0x0033, IOException -> 0x0036, MediaExportException -> 0x0039, TryCatch #2 {MediaExportException -> 0x0039, IOException -> 0x0036, Exception -> 0x0033, blocks: (B:9:0x002e, B:18:0x004b, B:48:0x0168, B:50:0x016e, B:52:0x0176, B:53:0x0179, B:57:0x01a1, B:21:0x0070, B:46:0x014b, B:33:0x00e6, B:35:0x00ec, B:37:0x00f4, B:38:0x00f7, B:40:0x00ff, B:42:0x0113, B:47:0x0155, B:32:0x00cd), top: B:73:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01a1 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0149 -> B:46:0x014b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 654
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C3283d.C3284f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: uq.d$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Landroid/net/Uri;", "<anonymous>", "(Lry0/M;)Landroid/net/Uri;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$exportImage$6", f = "MediaUtils.kt", l = {265, 277}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3285g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Uri>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ ContentResolver E;
        public final /* synthetic */ ImageInfo F;
        public final /* synthetic */ int G;
        public final /* synthetic */ Function1<Uri, Unit> H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3285g(ContentResolver contentResolver, ImageInfo imageInfo, int i, Function1<? super Uri, Unit> function1, Continuation<? super C3285g> continuation) {
            super(2, continuation);
            this.E = contentResolver;
            this.F = imageInfo;
            this.G = i;
            this.H = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3285g(this.E, this.F, this.G, this.H, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a3, code lost:
        
            if (r13.u(r3, r0, false, r12) == r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00ba A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 211
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C3283d.C3285g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Uri> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: uq.d$h */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils", f = "MediaUtils.kt", l = {48}, m = "exportVideo-0E7RQCE")
    public static final class h extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            Object objS = C3283d.this.s(null, null, this);
            return objS == a.f() ? objS : Result.a(objS);
        }
    }

    /* JADX INFO: renamed from: uq.d$i */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Result;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$exportVideo$2$1", f = "MediaUtils.kt", l = {}, m = "invokeSuspend")
    public static final class i extends SuspendLambda implements Function2<Result<? extends Integer>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ Continuation<Result<Integer>> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Continuation<? super Result<Integer>> continuation, Continuation<? super i> continuation2) {
            super(2, continuation2);
            this.E = continuation;
        }

        public final Object a(Object obj, Continuation<? super Unit> continuation) {
            return create(Result.a(obj), continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.E, continuation);
            iVar.D = obj;
            return iVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Result) obj).j(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            this.E.resumeWith(Result.b(Result.a(((Result) this.D).j())));
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: uq.d$j */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Result;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$exportVideo$3", f = "MediaUtils.kt", l = {}, m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function2<Result<? extends Integer>, Continuation<? super Unit>, Object> {
        public int C;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Object a(Object obj, Continuation<? super Unit> continuation) {
            return create(Result.a(obj), continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Result) obj).j(), (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: uq.d$k, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$exportVideo$4", f = "MediaUtils.kt", l = {63, 69, 74, 77, 80}, m = "invokeSuspend")
    public static final class C3286k extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String D;
        public final /* synthetic */ Function2<Result<Integer>, Continuation<? super Unit>, Object> E;
        public final /* synthetic */ Context F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3286k(String str, Function2<? super Result<Integer>, ? super Continuation<? super Unit>, ? extends Object> function2, Context context, Continuation<? super C3286k> continuation) {
            super(2, continuation);
            this.D = str;
            this.E = function2;
            this.F = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(Context context, Uri uri) {
            Intent flags = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri).setFlags(1);
            Intrinsics.i(flags, "setFlags(...)");
            context.sendBroadcast(flags);
            return Unit.a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3286k(this.D, this.E, this.F, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
        
            if (r15.invoke(r0, r14) == r1) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
        
            if (r14.invoke(r15, r13) != r1) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00ee, code lost:
        
            if (r14.invoke(r15, r13) != r1) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
        
            if (r14.invoke(r15, r13) != r1) goto L50;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 293
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C3283d.C3286k.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: uq.d$l, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Landroid/net/Uri;", "<anonymous>", "(Lry0/M;)Landroid/net/Uri;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$exportVideo$6", f = "MediaUtils.kt", l = {102, 114}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3287l extends SuspendLambda implements Function2<ry0.M, Continuation<? super Uri>, Object> {
        public Object C;
        public int D;
        public final /* synthetic */ ContentResolver E;
        public final /* synthetic */ File F;
        public final /* synthetic */ File G;
        public final /* synthetic */ Function1<Uri, Unit> H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3287l(ContentResolver contentResolver, File file, File file2, Function1<? super Uri, Unit> function1, Continuation<? super C3287l> continuation) {
            super(2, continuation);
            this.E = contentResolver;
            this.F = file;
            this.G = file2;
            this.H = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3287l(this.E, this.F, this.G, this.H, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
        
            if (r13.u(r14, r0, true, r12) == r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00b0 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.io.IOException {
            /*
                r13 = this;
                java.lang.Object r1 = rx0.a.f()
                int r0 = r13.D
                r2 = 2
                r3 = 1
                r4 = 0
                if (r0 == 0) goto L31
                if (r0 == r3) goto L21
                if (r0 != r2) goto L19
                java.lang.Object r0 = r13.C
                android.net.Uri r0 = (android.net.Uri) r0
                kotlin.ResultKt.b(r14)
                r12 = r13
                goto La0
            L19:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L21:
                java.lang.Object r0 = r13.C
                r5 = r0
                android.net.Uri r5 = (android.net.Uri) r5
                kotlin.ResultKt.b(r14)     // Catch: java.io.IOException -> L2c
                r12 = r13
                r0 = r5
                goto L77
            L2c:
                r0 = move-exception
                r14 = r0
                r12 = r13
                goto Lb8
            L31:
                kotlin.ResultKt.b(r14)
                android.content.ContentResolver r14 = r13.E     // Catch: java.lang.Exception -> L4f
                android.net.Uri r0 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Exception -> L4f
                uq.d r5 = ry0.C3283d.a     // Catch: java.lang.Exception -> L4f
                java.io.File r6 = r13.F     // Catch: java.lang.Exception -> L4f
                java.lang.String r6 = r6.getAbsolutePath()     // Catch: java.lang.Exception -> L4f
                java.lang.String r7 = "getAbsolutePath(...)"
                kotlin.jvm.internal.Intrinsics.i(r6, r7)     // Catch: java.lang.Exception -> L4f
                android.content.ContentValues r5 = ry0.C3283d.c(r5, r6)     // Catch: java.lang.Exception -> L4f
                android.net.Uri r14 = r14.insert(r0, r5)     // Catch: java.lang.Exception -> L4f
                r11 = r14
                goto L62
            L4f:
                r0 = move-exception
                r14 = r0
                Zq.c r0 = ry0.C1560c.a
                Zq.i r0 = r0.j()
                com.kakao.talk.core.exception.NonCrashLogException r5 = new com.kakao.talk.core.exception.NonCrashLogException
                java.lang.String r6 = "Fail insert video content values"
                r5.<init>(r6, r14)
                ry0.InterfaceC1569i.a.a(r0, r5, r4, r2, r4)
                r11 = r4
            L62:
                uq.d r7 = ry0.C3283d.a     // Catch: java.io.IOException -> Lb5
                android.content.ContentResolver r8 = r13.E     // Catch: java.io.IOException -> Lb5
                java.io.File r9 = r13.G     // Catch: java.io.IOException -> Lb5
                java.io.File r10 = r13.F     // Catch: java.io.IOException -> Lb5
                r13.C = r11     // Catch: java.io.IOException -> Lb5
                r13.D = r3     // Catch: java.io.IOException -> Lb5
                r12 = r13
                java.lang.Object r13 = ry0.C3283d.a(r7, r8, r9, r10, r11, r12)     // Catch: java.io.IOException -> Lb1
                if (r13 != r1) goto L76
                goto L9f
            L76:
                r0 = r11
            L77:
                if (r0 == 0) goto La0
                r13 = 0
                java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.d(r13)
                java.lang.String r14 = "is_pending"
                kotlin.Pair r13 = kotlin.TuplesKt.a(r14, r13)
                kotlin.Pair[] r13 = new kotlin.Pair[]{r13}
                android.content.ContentValues r13 = D2.a.a(r13)
                android.content.ContentResolver r14 = r12.E
                r14.update(r0, r13, r4, r4)
                uq.d r13 = ry0.C3283d.a
                android.content.ContentResolver r14 = r12.E
                r12.C = r0
                r12.D = r2
                java.lang.Object r13 = ry0.C3283d.f(r13, r14, r0, r3, r12)
                if (r13 != r1) goto La0
            L9f:
                return r1
            La0:
                if (r0 != 0) goto Lb0
                java.io.File r13 = r12.F
                android.net.Uri r13 = android.net.Uri.fromFile(r13)
                kotlin.jvm.functions.Function1<android.net.Uri, kotlin.Unit> r14 = r12.H
                if (r14 == 0) goto Laf
                r14.invoke(r13)
            Laf:
                return r13
            Lb0:
                return r0
            Lb1:
                r0 = move-exception
            Lb2:
                r14 = r0
                r5 = r11
                goto Lb8
            Lb5:
                r0 = move-exception
                r12 = r13
                goto Lb2
            Lb8:
                if (r5 == 0) goto Lbf
                android.content.ContentResolver r13 = r12.E
                r13.delete(r5, r4, r4)
            Lbf:
                java.io.File r13 = r12.F
                Mz0.k.n(r13)
                throw r14
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C3283d.C3287l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Uri> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: uq.d$m, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$generateMediaThumbnail$2", f = "MediaUtils.kt", l = {}, m = "invokeSuspend")
    public static final class C3288m extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Uri D;
        public final /* synthetic */ boolean E;
        public final /* synthetic */ ContentResolver F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3288m(Uri uri, boolean z, ContentResolver contentResolver, Continuation<? super C3288m> continuation) {
            super(2, continuation);
            this.D = uri;
            this.E = z;
            this.F = contentResolver;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3288m(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            long id = ContentUris.parseId(this.D);
            if (this.E) {
                MediaStore.Video.Thumbnails.getThumbnail(this.F, id, 1, null);
            } else {
                MediaStore.Images.Thumbnails.getThumbnail(this.F, id, 1, null);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: uq.d$n, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Luq/d$a;", "<anonymous>", "(Lry0/M;)Luq/d$a;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.MediaUtils$makeImageInfo$2", f = "MediaUtils.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C3289n extends SuspendLambda implements Function2<ry0.M, Continuation<? super ImageInfo>, Object> {
        public int C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ long F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3289n(String str, String str2, long j, Continuation<? super C3289n> continuation) {
            super(2, continuation);
            this.D = str;
            this.E = str2;
            this.F = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C3289n(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            int i;
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            File file = new File(this.D);
            if (!file.exists()) {
                throw new MediaExportException(-2, null, null, 6, null);
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            String str = this.D;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            String str2 = options.outMimeType;
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str2);
            if (extensionFromMimeType == null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    EnumC3280a enumC3280aA = EnumC3280a.INSTANCE.a(fileInputStream);
                    CloseableKt.a(fileInputStream, (Throwable) null);
                    extensionFromMimeType = enumC3280aA.getExtension();
                } finally {
                }
            }
            C1064B c1064b = C1064B.a;
            String str3 = this.E;
            String str4 = StringsKt__StringsKt.z0(extensionFromMimeType) ? null : extensionFromMimeType;
            if (str4 == null) {
                str4 = "jpg";
            }
            File fileE = c1064b.E(str3, str4);
            fileE.setLastModified(Duration.r(this.F));
            int i2 = 0;
            try {
                i = new m3.a(this.D).i("Orientation", 0);
            } catch (Exception unused) {
                i = 0;
            }
            long j = this.F;
            Intrinsics.g(str2);
            if (i == 3) {
                i2 = 180;
            } else if (i == 6) {
                i2 = 90;
            } else if (i == 8) {
                i2 = 270;
            }
            return new ImageInfo(file, fileE, j, str2, i2, null);
        }

        public final Object invoke(ry0.M m, Continuation<? super ImageInfo> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(C3283d c3283d, Context context, List list, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = Kp.c.b(b.a);
        }
        if ((i2 & 4) != 0) {
            function2 = new e(null);
        }
        c3283d.l(context, list, function2);
    }

    public static /* synthetic */ Object o(C3283d c3283d, Context context, List list, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = Kp.c.b(b.a);
        }
        return c3283d.n(context, list, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r(C3283d c3283d, Context context, String str, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = Kp.c.b(b.a);
        }
        if ((i2 & 4) != 0) {
            function2 = new j(null);
        }
        c3283d.q(context, str, function2);
    }

    public static /* synthetic */ Object t(C3283d c3283d, Context context, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = Kp.c.b(b.a);
        }
        return c3283d.s(context, str, continuation);
    }

    public final Object h(ContentResolver contentResolver, File file, File file2, Uri uri, Continuation<? super Unit> continuation) {
        Object objG = ry0.i.g(d0.b(), new M(uri, file2, contentResolver, file, null), continuation);
        return objG == a.f() ? objG : Unit.a;
    }

    public final ContentValues i(ImageInfo imageInfo, String postfix) {
        CharSequence charSequence = DateFormat.format("yyyy_MM_dd kk:mm", Duration.r(imageInfo.getCurrent()));
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", "KakaoTalk_" + ((Object) charSequence) + " " + postfix);
        contentValues.put("date_added", Long.valueOf(Duration.u(imageInfo.getCurrent())));
        contentValues.put("date_modified", Long.valueOf(Duration.u(imageInfo.getCurrent())));
        contentValues.put("mime_type", imageInfo.getMimeType());
        contentValues.put("_size", Long.valueOf(imageInfo.getSourceFile().length()));
        C1064B c1064b = C1064B.a;
        if (c1064b.V()) {
            contentValues.put("relative_path", c1064b.d0());
        } else {
            contentValues.put("_data", imageInfo.getTargetFile().getAbsolutePath());
        }
        contentValues.put("orientation", Integer.valueOf(imageInfo.getDegree()));
        contentValues.put("is_pending", (Integer) 1);
        return contentValues;
    }

    public final ContentValues j(String path) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strValueOf = String.valueOf(DateFormat.format("yyyy_MM_dd kk:mm", jCurrentTimeMillis));
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", strValueOf);
        contentValues.put("_display_name", strValueOf);
        long j2 = jCurrentTimeMillis / ((long) 1000);
        contentValues.put("date_added", Long.valueOf(j2));
        contentValues.put("date_modified", Long.valueOf(j2));
        contentValues.put("mime_type", EnumC3281b.MP4.getMimeType());
        C1064B c1064b = C1064B.a;
        if (c1064b.V()) {
            contentValues.put("relative_path", c1064b.c0());
        } else {
            contentValues.put("_data", path);
        }
        contentValues.put("is_pending", (Integer) 1);
        if (i50.b.a.b()) {
            contentValues.put("artist", "Kakao");
        }
        return contentValues;
    }

    public final Object k(ContentResolver contentResolver, ImageInfo imageInfo, int i2, Function1<? super Uri, Unit> function1, Continuation<? super Uri> continuation) {
        return ry0.i.g(d0.b(), new C3285g(contentResolver, imageInfo, i2, function1, null), continuation);
    }

    public final void l(Context context, List<String> paths, Function2<? super Result<Integer>, ? super Continuation<? super Unit>, ? extends Object> onComplete) {
        Intrinsics.j(context, "context");
        Intrinsics.j(paths, "paths");
        Intrinsics.j(onComplete, "onComplete");
        ry0.i.d(N.a(d0.a().plus(Y40.b.a())), (CoroutineContext) null, (O) null, new C3284f(paths, onComplete, context, null), 3, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(android.content.Context r5, java.util.List<java.lang.String> r6, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Integer>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ry0.C3283d.c
            if (r0 == 0) goto L13
            r0 = r7
            uq.d$c r0 = (ry0.C3283d.c) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            uq.d$c r0 = new uq.d$c
            r0.<init>(r7)
        L18:
            java.lang.Object r4 = r0.E
            java.lang.Object r7 = rx0.a.f()
            int r1 = r0.G
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            java.lang.Object r5 = r0.D
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r5 = r0.C
            android.content.Context r5 = (android.content.Context) r5
            kotlin.ResultKt.b(r4)
            goto L66
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.b(r4)
            r0.C = r5
            r0.D = r6
            r0.G = r2
            kotlin.coroutines.SafeContinuation r4 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.c(r0)
            r4.<init>(r1)
            uq.d r1 = ry0.C3283d.a
            uq.d$d r2 = new uq.d$d
            r3 = 0
            r2.<init>(r4, r3)
            r1.l(r5, r6, r2)
            java.lang.Object r4 = r4.a()
            java.lang.Object r5 = rx0.a.f()
            if (r4 != r5) goto L63
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)
        L63:
            if (r4 != r7) goto L66
            return r7
        L66:
            kotlin.Result r4 = (kotlin.Result) r4
            java.lang.Object r4 = r4.j()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3283d.n(android.content.Context, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object p(ContentResolver contentResolver, File file, File file2, Function1<? super Uri, Unit> function1, Continuation<? super Uri> continuation) {
        return ry0.i.g(d0.b(), new C3287l(contentResolver, file2, file, function1, null), continuation);
    }

    public final void q(Context context, String path, Function2<? super Result<Integer>, ? super Continuation<? super Unit>, ? extends Object> onComplete) {
        Intrinsics.j(context, "context");
        Intrinsics.j(path, "path");
        Intrinsics.j(onComplete, "onComplete");
        ry0.i.d(N.a(d0.a()), (CoroutineContext) null, (O) null, new C3286k(path, onComplete, context, null), 3, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(android.content.Context r5, java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Integer>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ry0.C3283d.h
            if (r0 == 0) goto L13
            r0 = r7
            uq.d$h r0 = (ry0.C3283d.h) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            uq.d$h r0 = new uq.d$h
            r0.<init>(r7)
        L18:
            java.lang.Object r4 = r0.E
            java.lang.Object r7 = rx0.a.f()
            int r1 = r0.G
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            java.lang.Object r5 = r0.D
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.C
            android.content.Context r5 = (android.content.Context) r5
            kotlin.ResultKt.b(r4)
            goto L66
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.b(r4)
            r0.C = r5
            r0.D = r6
            r0.G = r2
            kotlin.coroutines.SafeContinuation r4 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.c(r0)
            r4.<init>(r1)
            uq.d r1 = ry0.C3283d.a
            uq.d$i r2 = new uq.d$i
            r3 = 0
            r2.<init>(r4, r3)
            r1.q(r5, r6, r2)
            java.lang.Object r4 = r4.a()
            java.lang.Object r5 = rx0.a.f()
            if (r4 != r5) goto L63
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)
        L63:
            if (r4 != r7) goto L66
            return r7
        L66:
            kotlin.Result r4 = (kotlin.Result) r4
            java.lang.Object r4 = r4.j()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3283d.s(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object u(ContentResolver contentResolver, Uri uri, boolean z, Continuation<? super Unit> continuation) {
        ry0.i.d(N.a(continuation.getContext().plus(Y40.b.a())), (CoroutineContext) null, (O) null, new C3288m(uri, z, contentResolver, null), 3, (Object) null);
        return Unit.a;
    }

    public final Bitmap v(Context context, Uri uri, Size size) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        Intrinsics.j(size, "size");
        if (size.getWidth() <= 0 || size.getHeight() <= 0) {
            throw new IllegalArgumentException("Thumbnail size must be greater than zero");
        }
        return context.getContentResolver().loadThumbnail(uri, size, null);
    }

    public final Object w(String str, String str2, long j2, Continuation<? super ImageInfo> continuation) {
        return ry0.i.g(d0.b(), new C3289n(str, str2, j2, null), continuation);
    }
}
