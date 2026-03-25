package uy0;

import Bs.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DummyConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR\"\u0010$\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b \u0010\u000e\"\u0004\b#\u0010\u0017R$\u0010'\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\u001a\u0010)\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b\u0013\u0010\u001cR\u001a\u0010+\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b*\u0010\u001cR\"\u00102\u001a\u00020,8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b\u0019\u0010/\"\u0004\b0\u00101R\u001a\u00103\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b(\u0010\u000eR\"\u00109\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b4\u00106\"\u0004\b7\u00108R\"\u0010;\u001a\u00020\f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b-\u0010\u000e\"\u0004\b:\u0010\u0017¨\u0006<"}, d2 = {"LAs/b;", "LBs/a;", "<init>", "()V", "", "clear", "j", "", "chatId", "userId", "t", "(JJ)V", "", "n", "()Z", "v", "l", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Z", "isReinstallUser", "m", "(Z)V", "", "c", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setDownloadBaseUrl", "(Ljava/lang/String;)V", "downloadBaseUrl", "d", "f", "driveKageBaseUrl", "q", "deviceStorageManagement", "s", "u", "deviceStorageManagementReferer", "g", "videoThumbnailDownloadPostfix", "a", "photoThumbnailDownloadPostfix", "", "i", "I", "()I", "r", "(I)V", "filePathMigrationResult", "isDrawerBackupRunning", "k", "J", "()J", "o", "(J)V", "freeBackupChatLogLimit", "p", "isFirstVisitBackupMenu", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static boolean isReinstallUser;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static boolean deviceStorageManagement;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static String deviceStorageManagementReferer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final boolean isDrawerBackupRunning = false;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static long freeBackupChatLogLimit;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static boolean isFirstVisitBackupMenu;
    public static final b a = new b();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static String downloadBaseUrl = "";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final String driveKageBaseUrl = "";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final String videoThumbnailDownloadPostfix = "";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final String photoThumbnailDownloadPostfix = "";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static int filePathMigrationResult = 1;
    public static final int m = 8;

    @Override // Bs.a
    public String a() {
        return photoThumbnailDownloadPostfix;
    }

    @Override // Bs.a
    public String b() {
        return videoThumbnailDownloadPostfix;
    }

    @Override // Bs.a
    public int c() {
        return filePathMigrationResult;
    }

    @Override // Bs.a
    public boolean d() {
        return deviceStorageManagement;
    }

    @Override // Bs.a
    public Object e(Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Bs.a
    public String f() {
        return driveKageBaseUrl;
    }

    @Override // Bs.a
    public boolean g() {
        return isDrawerBackupRunning;
    }

    @Override // Bs.a
    public String h() {
        return downloadBaseUrl;
    }

    @Override // Bs.a
    public boolean i() {
        return isFirstVisitBackupMenu;
    }

    @Override // Bs.a
    public long k() {
        return freeBackupChatLogLimit;
    }

    @Override // Bs.a
    public boolean l() {
        return false;
    }

    @Override // Bs.a
    public void m(boolean z) {
        isReinstallUser = z;
    }

    @Override // Bs.a
    public boolean n() {
        return false;
    }

    @Override // Bs.a
    public void o(long j) {
        freeBackupChatLogLimit = j;
    }

    @Override // Bs.a
    public void p(boolean z) {
        isFirstVisitBackupMenu = z;
    }

    @Override // Bs.a
    public void q(boolean z) {
        deviceStorageManagement = z;
    }

    @Override // Bs.a
    public void r(int i) {
        filePathMigrationResult = i;
    }

    @Override // Bs.a
    public String s() {
        return deviceStorageManagementReferer;
    }

    @Override // Bs.a
    public void u(String str) {
        deviceStorageManagementReferer = str;
    }

    @Override // Bs.a
    public void clear() {
    }

    @Override // Bs.a
    public void j() {
    }

    @Override // Bs.a
    public void v() {
    }

    @Override // Bs.a
    public void t(long chatId, long userId) {
    }
}
