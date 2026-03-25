package fs;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C1064B;

/* JADX INFO: compiled from: DatabaseMigrations.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lfs/b;", "", "<init>", "()V", "", "databaseName", "", "a", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final b a = new b();

    public final void a(String databaseName) {
        Intrinsics.j(databaseName, "databaseName");
        File fileP = C1064B.P(C1064B.a, null, 1, null);
        File file = new File(fileP, databaseName.hashCode() + ".temp");
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(fileP, databaseName.hashCode() + ".tmp");
        if (file2.exists()) {
            file2.delete();
        }
        File file3 = new File(fileP, "d.backup");
        if (file3.exists()) {
            file3.delete();
        }
        File file4 = new File(fileP, databaseName.hashCode() + ".backup");
        if (file4.exists()) {
            file4.delete();
        }
    }
}
