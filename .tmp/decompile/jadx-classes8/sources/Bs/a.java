package Bs;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IDrawerConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u001a\u001a\u00020\u00158&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u001c\u0010\u001f\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u0014R\u001e\u0010\"\u001a\u0004\u0018\u00010\u00158&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u0014\u0010$\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0017R\u0014\u0010&\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0017R\u001c\u0010,\u001a\u00020'8&@&X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\rR\u001c\u00103\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00106\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b4\u0010\r\"\u0004\b5\u0010\u0014¨\u00067"}, d2 = {"LBs/a;", "", "", "clear", "()V", "j", "", "chatId", "userId", "t", "(JJ)V", "", "n", "()Z", "v", "l", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReinstallUser", "m", "(Z)V", "", "h", "()Ljava/lang/String;", "setDownloadBaseUrl", "(Ljava/lang/String;)V", "downloadBaseUrl", "f", "driveKageBaseUrl", "d", "q", "deviceStorageManagement", "s", "u", "deviceStorageManagementReferer", "b", "videoThumbnailDownloadPostfix", "a", "photoThumbnailDownloadPostfix", "", "c", "()I", "r", "(I)V", "filePathMigrationResult", "g", "isDrawerBackupRunning", "k", "()J", "o", "(J)V", "freeBackupChatLogLimit", "i", "p", "isFirstVisitBackupMenu", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    String a();

    String b();

    int c();

    void clear();

    boolean d();

    Object e(Continuation<? super Unit> continuation);

    String f();

    boolean g();

    String h();

    boolean i();

    void j();

    long k();

    boolean l();

    void m(boolean z);

    boolean n();

    void o(long j);

    void p(boolean z);

    void q(boolean z);

    void r(int i);

    String s();

    void t(long chatId, long userId);

    void u(String str);

    void v();
}
