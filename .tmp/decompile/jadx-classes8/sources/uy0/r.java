package uy0;

import Bs.c;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: DummyWarehouseConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\r\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R>\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017`\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u00178\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020\u00178\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b\u0007\u0010\"R\"\u0010&\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010\b\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR\"\u0010,\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010+R\u001a\u0010.\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b-\u0010\u0010\u001a\u0004\b\u0019\u0010\u0011¨\u0006/"}, d2 = {"LAs/r;", "LBs/c;", "<init>", "()V", "", "clear", "", "b", "Z", "f", "()Z", "setWarehouseDeleteForeverDebug", "(Z)V", "isWarehouseDeleteForeverDebug", "", "c", "I", "()I", "setHostDeleteAvailableTime", "(I)V", "hostDeleteAvailableTime", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "e", "()Ljava/util/HashMap;", "setBaseUrlCache", "(Ljava/util/HashMap;)V", "baseUrlCache", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "photoThumbnailDownloadPostfix", "videoThumbnailDownloadPostfix", "g", "isWarehouseRegisterExchangeKeys", "setWarehouseRegisterExchangeKeys", "h", "getPublicKeyFromExchangeKeys", "setPublicKeyFromExchangeKeys", "(Ljava/lang/String;)V", "publicKeyFromExchangeKeys", "i", "maxNameSize", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r implements c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static boolean isWarehouseDeleteForeverDebug;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final int maxNameSize = 0;
    public static final r a = new r();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static int hostDeleteAvailableTime = 2880;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static HashMap<Long, String> baseUrlCache = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final String photoThumbnailDownloadPostfix = "";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final String videoThumbnailDownloadPostfix = "";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static boolean isWarehouseRegisterExchangeKeys = true;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static String publicKeyFromExchangeKeys = "";
    public static final int j = 8;

    @Override // Bs.c
    public String a() {
        return photoThumbnailDownloadPostfix;
    }

    @Override // Bs.c
    public String b() {
        return videoThumbnailDownloadPostfix;
    }

    @Override // Bs.c
    public int c() {
        return hostDeleteAvailableTime;
    }

    @Override // Bs.c
    public int d() {
        return maxNameSize;
    }

    @Override // Bs.c
    public HashMap<Long, String> e() {
        return baseUrlCache;
    }

    @Override // Bs.c
    public boolean f() {
        return isWarehouseDeleteForeverDebug;
    }

    @Override // Bs.c
    public void clear() {
    }
}
