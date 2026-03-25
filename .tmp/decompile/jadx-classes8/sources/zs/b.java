package zs;

import Au.c;
import com.kakao.talk.drawer.drive.model.CloudDownloadInfo;
import java.io.File;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IDriveDownload.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\nH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u000eH&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010 \u001a\u00020\u001f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H&¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lzs/b;", "", "LAu/c;", "contentType", "Ljava/io/File;", "g", "(LAu/c;)Ljava/io/File;", "e", "()Ljava/io/File;", "dir", "", "originalFilename", "f", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;", "cloudDownloadInfo", "", "a", "(Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;)Z", "downloadId", "c", "(Ljava/lang/String;)Z", "downloadInfo", "b", "(Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;)Ljava/io/File;", "", "d", "(Lcom/kakao/talk/drawer/drive/model/CloudDownloadInfo;)J", "", "exportPublicExternal", "useNotification", "", "h", "(Ljava/util/List;ZZ)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: IDriveDownload.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(b bVar, List list, boolean z, boolean z2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startDriveDownloadWorker");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            bVar.h(list, z, z2);
        }
    }

    boolean a(CloudDownloadInfo cloudDownloadInfo);

    File b(CloudDownloadInfo downloadInfo);

    boolean c(String downloadId);

    long d(CloudDownloadInfo cloudDownloadInfo);

    File e();

    File f(File dir, String originalFilename);

    File g(c contentType);

    void h(List<CloudDownloadInfo> downloadInfo, boolean exportPublicExternal, boolean useNotification);
}
