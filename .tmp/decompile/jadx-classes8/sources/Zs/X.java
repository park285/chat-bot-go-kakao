package Zs;

import Bs.a;
import Bs.d;
import Gs.c;
import android.content.Context;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.drawer.routing.DrawerRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import uy0.e;
import uy0.f;
import uy0.g;
import uy0.h;
import uy0.i;
import uy0.j;
import uy0.k;
import uy0.l;
import uy0.m;
import uy0.n;
import uy0.o;
import uy0.p;
import uy0.q;
import uy0.r;
import uy0.s;
import uy0.t;
import uy0.u;
import uy0.w;
import ws.b;

/* JADX INFO: compiled from: DrawerFeatureDefault.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010%\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010*\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010/\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00104\u001a\u0002038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u00109\u001a\u0002088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010>\u001a\u00020=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010C\u001a\u00020B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010H\u001a\u00020G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010M\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010R\u001a\u00020Q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010W\u001a\u00020V8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010\\\u001a\u00020[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010a\u001a\u00020`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010f\u001a\u00020e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010k\u001a\u00020j8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001a\u0010p\u001a\u00020o8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0014\u0010w\u001a\u00020t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v¨\u0006x"}, d2 = {"LZs/X;", "Lcom/kakao/talk/drawer/DrawerFeature;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "LBs/a;", "config", "LBs/a;", "getConfig", "()LBs/a;", "LBs/b;", "drawerUserInfo", "LBs/b;", "getDrawerUserInfo", "()LBs/b;", "LBs/c;", "warehouseConfig", "LBs/c;", "getWarehouseConfig", "()LBs/c;", "LBs/d;", "warehouseInfo", "LBs/d;", "getWarehouseInfo", "()LBs/d;", "LEs/b;", "drawerShare", "LEs/b;", "getDrawerShare", "()LEs/b;", "LEs/c;", "driveShare", "LEs/c;", "getDriveShare", "()LEs/c;", "LEs/d;", "warehouseShare", "LEs/d;", "getWarehouseShare", "()LEs/d;", "LEs/a;", "drawerConnection", "LEs/a;", "getDrawerConnection", "()LEs/a;", "LCs/a;", "intent", "LCs/a;", "getIntent", "()LCs/a;", "Lys/a;", "dialog", "Lys/a;", "getDialog", "()Lys/a;", "Lvs/b;", "talkDataAddBookmarkUseCase", "Lvs/b;", "getTalkDataAddBookmarkUseCase", "()Lvs/b;", "Lxs/b;", "warehouseLostChatLog", "Lxs/b;", "getWarehouseLostChatLog", "()Lxs/b;", "Lxs/a;", "warehouseChatLogLoad", "Lxs/a;", "getWarehouseChatLogLoad", "()Lxs/a;", "LFs/a;", "storageManager", "LFs/a;", "getStorageManager", "()LFs/a;", "LGs/b;", "drawerModuleUtils", "LGs/b;", "getDrawerModuleUtils", "()LGs/b;", "LGs/d;", "warehouseModuleUtils", "LGs/d;", "getWarehouseModuleUtils", "()LGs/d;", "LDs/b;", "drawerImagePicker", "LDs/b;", "getDrawerImagePicker", "()LDs/b;", "Lzs/a;", "drawerFileWithAudioDownloader", "Lzs/a;", "getDrawerFileWithAudioDownloader", "()Lzs/a;", "LGs/c;", "drawerTracker", "LGs/c;", "getDrawerTracker", "()LGs/c;", "Lws/b;", "callBackup", "Lws/b;", "getCallBackup", "()Lws/b;", "Lcom/kakao/talk/drawer/routing/DrawerRouter;", "router", "Lcom/kakao/talk/drawer/routing/DrawerRouter;", "getRouter", "()Lcom/kakao/talk/drawer/routing/DrawerRouter;", "LDs/c;", "friendPickerComponent", "LDs/c;", "getFriendPickerComponent", "()LDs/c;", "Lzs/b;", "getDownload", "()Lzs/b;", "download", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class X implements DrawerFeature {
    public static final int $stable = 0;
    private final b callBackup;
    private final a config;
    private final ys.a dialog;
    private final Es.a drawerConnection;
    private final zs.a drawerFileWithAudioDownloader;
    private final Ds.b drawerImagePicker;
    private final Gs.b drawerModuleUtils;
    private final Es.b drawerShare;
    private final c drawerTracker;
    private final Bs.b drawerUserInfo;
    private final Es.c driveShare;
    private final Ds.c friendPickerComponent;
    private final Cs.a intent;
    private final DrawerRouter router;
    private final Fs.a storageManager;
    private final vs.b talkDataAddBookmarkUseCase;
    private final xs.a warehouseChatLogLoad;
    private final Bs.c warehouseConfig;
    private final d warehouseInfo;
    private final xs.b warehouseLostChatLog;
    private final Gs.d warehouseModuleUtils;
    private final Es.d warehouseShare;

    public X(Context context) {
        Intrinsics.j(context, "context");
        this.config = uy0.b.a;
        this.drawerUserInfo = m.a;
        this.warehouseConfig = r.a;
        this.warehouseInfo = s.a;
        this.drawerShare = i.a;
        this.driveShare = n.a;
        this.warehouseShare = u.a;
        this.drawerConnection = uy0.c.a;
        this.intent = f.a;
        this.dialog = uy0.d.a;
        this.talkDataAddBookmarkUseCase = k.a;
        this.warehouseLostChatLog = t.a;
        this.warehouseChatLogLoad = q.a;
        this.storageManager = j.a;
        this.drawerModuleUtils = g.a;
        this.warehouseModuleUtils = w.a;
        this.drawerImagePicker = e.a;
        this.drawerFileWithAudioDownloader = o.C;
        this.drawerTracker = l.a;
        this.callBackup = uy0.a.a;
        this.router = new h(context);
        this.friendPickerComponent = p.a;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public b getCallBackup() {
        return this.callBackup;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public a getConfig() {
        return this.config;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public ys.a getDialog() {
        return this.dialog;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public zs.b getDownload() {
        throw new UnsupportedOperationException("DummyDownload does not support feature.");
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Es.a getDrawerConnection() {
        return this.drawerConnection;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public zs.a getDrawerFileWithAudioDownloader() {
        return this.drawerFileWithAudioDownloader;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Ds.b getDrawerImagePicker() {
        return this.drawerImagePicker;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Gs.b getDrawerModuleUtils() {
        return this.drawerModuleUtils;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Es.b getDrawerShare() {
        return this.drawerShare;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public c getDrawerTracker() {
        return this.drawerTracker;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Bs.b getDrawerUserInfo() {
        return this.drawerUserInfo;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Es.c getDriveShare() {
        return this.driveShare;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Ds.c getFriendPickerComponent() {
        return this.friendPickerComponent;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Cs.a getIntent() {
        return this.intent;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public DrawerRouter getRouter() {
        return this.router;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Fs.a getStorageManager() {
        return this.storageManager;
    }

    public vs.b getTalkDataAddBookmarkUseCase() {
        return this.talkDataAddBookmarkUseCase;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public xs.a getWarehouseChatLogLoad() {
        return this.warehouseChatLogLoad;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Bs.c getWarehouseConfig() {
        return this.warehouseConfig;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public d getWarehouseInfo() {
        return this.warehouseInfo;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public xs.b getWarehouseLostChatLog() {
        return this.warehouseLostChatLog;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Gs.d getWarehouseModuleUtils() {
        return this.warehouseModuleUtils;
    }

    @Override // com.kakao.talk.drawer.DrawerFeature
    public Es.d getWarehouseShare() {
        return this.warehouseShare;
    }
}
