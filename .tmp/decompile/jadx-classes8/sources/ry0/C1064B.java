package ry0;

import Kp.b;
import Kp.c;
import android.net.Uri;
import android.os.Environment;
import iy0.s;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import rx0.a;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: Ur.B, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StorageUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\bJ\u0019\u0010\u001d\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001d\u0010\fJ\u0019\u0010\u001e\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010\bJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b \u0010\fJ\u0019\u0010!\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b!\u0010\fJ\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\t¢\u0006\u0004\b#\u0010\fJ\u0015\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020\t¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b'\u0010\bJ\u0019\u0010(\u001a\u00020\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b(\u0010\fJ\r\u0010)\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\bJ\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\bJ\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\bJ\r\u0010,\u001a\u00020\u0006¢\u0006\u0004\b,\u0010\bJ\r\u0010-\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\bJ\r\u0010.\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\bJ!\u00101\u001a\u00020\u00062\b\b\u0002\u0010/\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\bJ\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\bJ\u0017\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00062\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b;\u0010\fJ\r\u0010<\u001a\u00020\t¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\t¢\u0006\u0004\b>\u0010=J\r\u0010?\u001a\u00020\t¢\u0006\u0004\b?\u0010=J\u0015\u0010@\u001a\u00020\u00062\u0006\u00100\u001a\u00020\t¢\u0006\u0004\b@\u0010\fJ\u0019\u0010A\u001a\u00020\u00062\n\b\u0002\u00100\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bA\u0010\fJ\r\u0010B\u001a\u00020\u0006¢\u0006\u0004\bB\u0010\bJ\r\u0010C\u001a\u00020\u0006¢\u0006\u0004\bC\u0010\bJ\r\u0010D\u001a\u00020\u0004¢\u0006\u0004\bD\u0010\u0003J\u0015\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060E¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u000207¢\u0006\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u001b\u0010R\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010\bR\u0011\u0010T\u001a\u0002078F¢\u0006\u0006\u001a\u0004\bS\u0010I¨\u0006U"}, d2 = {"LUr/B;", "", "<init>", "()V", "", "X", "Ljava/io/File;", "t", "()Ljava/io/File;", "", "type", "G", "(Ljava/lang/String;)Ljava/io/File;", "g", "h", "e0", "directory", "i", "(Ljava/io/File;)V", "S", "D", "C", "file", "j", "(Ljava/io/File;)Ljava/io/File;", "Y", "W", "U", "child", "m", "Q", "r", "s", "O", "name", "q", "Ljava/io/FileInputStream;", "f0", "(Ljava/lang/String;)Ljava/io/FileInputStream;", "T", "y", "x", "w", "H", "B", "K", "v", "baseName", "extension", "E", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "o", "p", "Landroid/net/Uri;", "uri", "", "a0", "(Landroid/net/Uri;)Z", "format", "I", "d0", "()Ljava/lang/String;", "b0", "c0", "u", "M", "L", "A", "e", "", "l", "()[Ljava/io/File;", "V", "()Z", "b", "Ljava/io/File;", "appDefaultCacheDir", "c", "appDefaultContentsDir", "d", "Lkotlin/Lazy;", "k", "appTempDir", "Z", "isExternalStorageAvailable", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1064B {
    public static final C1064B a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static File appDefaultCacheDir;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static File appDefaultContentsDir;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Lazy appTempDir;
    public static final int e;

    /* JADX INFO: renamed from: Ur.B$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: StorageUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.util.StorageUtils$appTempDir$2$1", f = "StorageUtils.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C1064B.a.e0();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Ur.B$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: StorageUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.util.StorageUtils$createNoMediaFile$1", f = "StorageUtils.kt", l = {}, m = "invokeSuspend")
    public static final class C1065b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ File D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1065b(File file, Continuation<? super C1065b> continuation) {
            super(2, continuation);
            this.D = file;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1065b(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            try {
                new File(this.D, ".nomedia").createNewFile();
            } catch (IOException unused) {
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    static {
        C1064B c1064b = new C1064B();
        a = c1064b;
        appTempDir = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ur.z
            public final Object invoke() {
                return C1064B.d();
            }
        });
        c1064b.Y();
        e = 8;
    }

    public static /* synthetic */ File F(C1064B c1064b, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = String.valueOf(C1079d.t());
        }
        return c1064b.E(str, str2);
    }

    public static /* synthetic */ File J(C1064B c1064b, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return c1064b.I(str);
    }

    public static /* synthetic */ File N(C1064B c1064b, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return c1064b.M(str);
    }

    public static /* synthetic */ File P(C1064B c1064b, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return c1064b.O(str);
    }

    public static /* synthetic */ File R(C1064B c1064b, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return c1064b.Q(str);
    }

    public static final File d() {
        i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
        return a.q("tmp");
    }

    public static final boolean f(long j, File file) {
        return file.lastModified() < j;
    }

    public static /* synthetic */ File n(C1064B c1064b, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return c1064b.m(str);
    }

    public static /* synthetic */ File z(C1064B c1064b, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return c1064b.y(str);
    }

    public final File A() {
        String str = Environment.DIRECTORY_DOCUMENTS;
        Intrinsics.i(str, "DIRECTORY_DOCUMENTS");
        return G(str);
    }

    public final File B() {
        return j(new File(x(), "download"));
    }

    public final File C() {
        String str = Environment.DIRECTORY_MUSIC;
        Intrinsics.i(str, "DIRECTORY_MUSIC");
        return G(str);
    }

    public final File D() {
        String str = Environment.DIRECTORY_PICTURES;
        Intrinsics.i(str, "DIRECTORY_PICTURES");
        return G(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File E(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "baseName"
            kotlin.jvm.internal.Intrinsics.j(r4, r0)
            java.io.File r0 = new java.io.File
            java.io.File r3 = r3.D()
            java.lang.String r1 = "KakaoTalk"
            r0.<init>(r3, r1)
            boolean r3 = r0.exists()
            if (r3 != 0) goto L19
            r0.mkdirs()
        L19:
            if (r5 == 0) goto L4e
            boolean r3 = kotlin.text.StringsKt__StringsKt.z0(r5)
            if (r3 == 0) goto L22
            goto L4e
        L22:
            Ur.h r3 = ry0.C1083h.a
            java.lang.String[] r3 = r3.e()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r1 = r5.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.i(r1, r2)
            boolean r3 = kotlin.collections.ArraysKt___ArraysKt.l0(r3, r1)
            if (r3 == 0) goto L4e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            java.lang.String r4 = "."
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            goto L5f
        L4e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            java.lang.String r4 = ".jpg"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L5f:
            java.io.File r4 = new java.io.File
            r4.<init>(r0, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1064B.E(java.lang.String, java.lang.String):java.io.File");
    }

    public final File G(String type) {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(type);
        Intrinsics.i(externalStoragePublicDirectory, "getExternalStoragePublicDirectory(...)");
        return j(externalStoragePublicDirectory);
    }

    public final File H() {
        return j(new File(x(), "tmp"));
    }

    public final File I(String format) {
        String strL = (format == null || StringsKt__StringsKt.z0(format)) ? "tmp" : new Regex("[\", *, /, :, <, >, ?, \\, |]").l(format, "_");
        return new File(H(), "temp_" + C1079d.t() + "." + strL);
    }

    public final File K() {
        return j(new File(x(), ".m"));
    }

    public final File L() {
        return new File(K(), "temp_" + C1079d.t() + ".tmp");
    }

    public final File M(String extension) {
        File fileY = y(c0());
        if (!fileY.exists()) {
            fileY.mkdirs();
        }
        if (extension == null || StringsKt__StringsKt.z0(extension)) {
            extension = "mp4";
        }
        return new File(fileY, "kakaotalk_" + C1079d.t() + "." + extension);
    }

    public final File O(String child) {
        if (child != null) {
            return new File(c.b(b.a).getFilesDir(), child);
        }
        File filesDir = c.b(b.a).getFilesDir();
        Intrinsics.g(filesDir);
        return filesDir;
    }

    public final File Q(String child) {
        if (child != null) {
            return new File(c.b(b.a).getCacheDir(), child);
        }
        File cacheDir = c.b(b.a).getCacheDir();
        Intrinsics.g(cacheDir);
        return cacheDir;
    }

    public final File S() {
        return j(new File(k(), "temp"));
    }

    public final File T() {
        return c.b(b.a).getObbDir();
    }

    public final File U() {
        File dataDirectory = Environment.getDataDirectory();
        Intrinsics.i(dataDirectory, "getDataDirectory(...)");
        return dataDirectory;
    }

    public final boolean V() {
        return !Environment.isExternalStorageLegacy();
    }

    public final void W() {
        appDefaultCacheDir = g();
    }

    public final void X() {
        appDefaultContentsDir = h();
    }

    public final void Y() {
        W();
        X();
    }

    public final boolean Z() {
        return Intrinsics.e("mounted", Environment.getExternalStorageState());
    }

    public final boolean a0(Uri uri) {
        String path;
        try {
            File fileJ = j(O("vcard"));
            if (uri != null && (path = uri.getPath()) != null) {
                String canonicalPath = new File(path).getParentFile().getCanonicalPath();
                Intrinsics.i(canonicalPath, "getCanonicalPath(...)");
                String canonicalPath2 = fileJ.getCanonicalPath();
                Intrinsics.i(canonicalPath2, "getCanonicalPath(...)");
                return s.Y(canonicalPath, canonicalPath2, false, 2, (Object) null);
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final String b0() {
        return Environment.DIRECTORY_DOWNLOADS + File.separator + "KakaoTalk";
    }

    public final String c0() {
        if (!V()) {
            return "video";
        }
        return Environment.DIRECTORY_MOVIES + File.separator + "KakaoTalk";
    }

    public final String d0() {
        return Environment.DIRECTORY_PICTURES + File.separator + "KakaoTalk";
    }

    public final void e() {
        final long jCurrentTimeMillis = System.currentTimeMillis() - ((long) 600000);
        File[] fileArr = {H(), S()};
        for (int i = 0; i < 2; i++) {
            File[] fileArrListFiles = fileArr[i].listFiles(new FileFilter() { // from class: Ur.A
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return C1064B.f(jCurrentTimeMillis, file);
                }
            });
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        }
    }

    public final void e0() {
        File file;
        String[] list;
        String[] list2;
        File file2;
        String[] list3;
        File file3 = appDefaultCacheDir;
        if (((file3 != null ? file3.list() : null) == null || ((file2 = appDefaultCacheDir) != null && (list3 = file2.list()) != null && list3.length == 0)) && (file = appDefaultCacheDir) != null) {
            a.i(file);
        }
        File fileH = H();
        if (fileH.list() == null || ((list2 = fileH.list()) != null && list2.length == 0)) {
            fileH.delete();
            fileH.mkdirs();
            i(fileH);
        }
        File fileX = x();
        if (fileX.list() == null || ((list = fileX.list()) != null && list.length == 0)) {
            i(fileX);
        }
    }

    public final FileInputStream f0(String name) throws FileNotFoundException {
        Intrinsics.j(name, "name");
        FileInputStream fileInputStreamOpenFileInput = c.b(b.a).openFileInput(name);
        Intrinsics.i(fileInputStreamOpenFileInput, "openFileInput(...)");
        return fileInputStreamOpenFileInput;
    }

    public final File g() {
        if (!Intrinsics.e("mounted", Environment.getExternalStorageState())) {
            return q("cache");
        }
        f.w(q("cache"));
        File fileR = r();
        return fileR == null ? j(new File(x(), "cache")) : fileR;
    }

    public final File h() {
        if (!Intrinsics.e("mounted", Environment.getExternalStorageState())) {
            return q("contents");
        }
        f.w(q("contents"));
        return w();
    }

    public final void i(File directory) {
        i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C1065b(directory, null), 3, (Object) null);
    }

    public final File j(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File k() {
        return (File) appTempDir.getValue();
    }

    public final File[] l() {
        return (File[]) CollectionsKt.mutableListOf(new File[]{R(this, null, 1, null), r()}).toArray(new File[0]);
    }

    public final File m(String child) {
        if (child != null) {
            return new File(c.b(b.a).getDataDir(), child);
        }
        File dataDir = c.b(b.a).getDataDir();
        Intrinsics.g(dataDir);
        return dataDir;
    }

    public final File o() {
        File file = appDefaultCacheDir;
        return file == null ? g() : file;
    }

    public final File p() {
        File file = appDefaultContentsDir;
        return file == null ? h() : file;
    }

    public final File q(String name) {
        Intrinsics.j(name, "name");
        File dir = c.b(b.a).getDir(name, 0);
        Intrinsics.i(dir, "getDir(...)");
        return dir;
    }

    public final File r() {
        return c.b(b.a).getExternalCacheDir();
    }

    public final File s(String child) {
        Intrinsics.j(child, "child");
        return new File(c.b(b.a).getExternalCacheDir(), child);
    }

    public final File t() {
        return c.b(b.a).getExternalFilesDir(null);
    }

    public final File u(String extension) {
        String str;
        Intrinsics.j(extension, "extension");
        File file = new File(C(), "KakaoTalk");
        file.mkdirs();
        if (StringsKt__StringsKt.z0(extension)) {
            str = V() ? "m4a" : "";
        } else {
            str = "." + extension;
        }
        return new File(file, "kakaotalk_" + C1079d.t() + str);
    }

    public final File v() {
        return j(new File(x(), "browser-photos"));
    }

    public final File w() {
        return j(new File(x(), "contents"));
    }

    public final File x() {
        File fileT = t();
        File parentFile = fileT != null ? fileT.getParentFile() : null;
        if (parentFile != null) {
            return parentFile;
        }
        return new File(z(this, null, 1, null) + "/Android/data/" + c.b(b.a).getPackageName());
    }

    public final File y(String child) {
        if (child != null) {
            return new File(Environment.getExternalStorageDirectory(), child);
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Intrinsics.g(externalStorageDirectory);
        return externalStorageDirectory;
    }
}
