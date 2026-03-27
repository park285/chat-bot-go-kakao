package vq;

import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1064B;

/* JADX INFO: renamed from: vq.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStoreConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014¨\u0006\u001e"}, d2 = {"Lvq/e;", "", "<init>", "()V", "", "bucketId", "", "Lvq/a;", "pickerType", "Lkotlin/Pair;", "", "", "b", "(JLjava/util/List;)Lkotlin/Pair;", "Landroid/content/Context;", "context", "", "f", "(Landroid/content/Context;)Z", "g", "()Z", "Landroid/net/Uri;", "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", "EXTERNAL_CONTENT_URI", "c", "Lkotlin/Lazy;", "d", "dataColumnAvailable", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3307e {
    public static final C3307e a = new C3307e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Uri EXTERNAL_CONTENT_URI;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy dataColumnAvailable;
    public static final int d;

    static {
        Uri contentUri = MediaStore.Files.getContentUri("external");
        Intrinsics.i(contentUri, "getContentUri(...)");
        EXTERNAL_CONTENT_URI = contentUri;
        dataColumnAvailable = LazyKt__LazyJVMKt.b(new Function0() { // from class: vq.d
            public final Object invoke() {
                return Boolean.valueOf(C3307e.c());
            }
        });
        d = 8;
    }

    public static final boolean c() {
        if (i50.b.a.d()) {
            return false;
        }
        C3307e c3307e = a;
        return (c3307e.g() && C1064B.a.V() && !c3307e.f(Kp.c.b(Kp.b.a))) ? false : true;
    }

    public final Pair<String, String[]> b(long bucketId, List<? extends EnumC3303a> pickerType) {
        Intrinsics.j(pickerType, "pickerType");
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        if (bucketId != Long.MIN_VALUE && bucketId != -9223372036854775807L && bucketId != -9223372036854775806L) {
            sb.append("bucket_id=?");
            sb.append(" AND ");
            arrayList.add(String.valueOf(bucketId));
        }
        if (i50.b.a.b() && bucketId == -9223372036854775806L) {
            sb.append("is_favorite=?");
            sb.append(" AND ");
            arrayList.add("1");
        }
        if (C3304b.c(pickerType)) {
            sb.append("media_type=?");
            sb.append(" AND ");
            arrayList.add("1");
        } else if (C3304b.d(pickerType) || (C3304b.b(pickerType) && bucketId == -9223372036854775807L)) {
            sb.append("media_type=?");
            sb.append(" AND ");
            arrayList.add("3");
        } else if (C3304b.b(pickerType)) {
            sb.append("(media_type=? OR media_type=?)");
            sb.append(" AND ");
            arrayList.add("1");
            arrayList.add("3");
        }
        sb.append("_size > 0");
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return TuplesKt.a(string, arrayList.toArray(new String[0]));
    }

    public final boolean d() {
        return ((Boolean) dataColumnAvailable.getValue()).booleanValue();
    }

    public final Uri e() {
        return EXTERNAL_CONTENT_URI;
    }

    public final boolean f(Context context) {
        return D2.b.checkSelfPermission(context, "android.permission.ACCESS_MEDIA_LOCATION") != 0;
    }

    public final boolean g() {
        try {
            UserHandle userHandleMyUserHandle = Process.myUserHandle();
            Object systemService = Kp.c.b(Kp.b.a).getSystemService("user");
            Intrinsics.h(systemService, "null cannot be cast to non-null type android.os.UserManager");
            return ((UserManager) systemService).getSerialNumberForUser(userHandleMyUserHandle) == 0;
        } catch (Exception unused) {
            return true;
        }
    }
}
