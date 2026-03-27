package com.kakao.talk.drawer;

import Bs.a;
import Bs.d;
import Gs.c;
import com.kakao.talk.drawer.routing.DrawerRouter;
import kotlin.Metadata;
import ws.b;

/* JADX INFO: compiled from: DrawerFeature.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8&X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lcom/kakao/talk/drawer/DrawerFeature;", "", "LBs/a;", "getConfig", "()LBs/a;", "config", "LBs/b;", "getDrawerUserInfo", "()LBs/b;", "drawerUserInfo", "LBs/c;", "getWarehouseConfig", "()LBs/c;", "warehouseConfig", "LBs/d;", "getWarehouseInfo", "()LBs/d;", "warehouseInfo", "LEs/b;", "getDrawerShare", "()LEs/b;", "drawerShare", "LEs/c;", "getDriveShare", "()LEs/c;", "driveShare", "LEs/d;", "getWarehouseShare", "()LEs/d;", "warehouseShare", "LEs/a;", "getDrawerConnection", "()LEs/a;", "drawerConnection", "LCs/a;", "getIntent", "()LCs/a;", "intent", "Lys/a;", "getDialog", "()Lys/a;", "dialog", "Lzs/b;", "getDownload", "()Lzs/b;", "download", "Lxs/b;", "getWarehouseLostChatLog", "()Lxs/b;", "warehouseLostChatLog", "Lxs/a;", "getWarehouseChatLogLoad", "()Lxs/a;", "warehouseChatLogLoad", "LDs/b;", "getDrawerImagePicker", "()LDs/b;", "drawerImagePicker", "LFs/a;", "getStorageManager", "()LFs/a;", "storageManager", "LGs/b;", "getDrawerModuleUtils", "()LGs/b;", "drawerModuleUtils", "LGs/d;", "getWarehouseModuleUtils", "()LGs/d;", "warehouseModuleUtils", "Lzs/a;", "getDrawerFileWithAudioDownloader", "()Lzs/a;", "drawerFileWithAudioDownloader", "LGs/c;", "getDrawerTracker", "()LGs/c;", "drawerTracker", "Lws/b;", "getCallBackup", "()Lws/b;", "callBackup", "Lcom/kakao/talk/drawer/routing/DrawerRouter;", "getRouter", "()Lcom/kakao/talk/drawer/routing/DrawerRouter;", "router", "LDs/c;", "getFriendPickerComponent", "()LDs/c;", "friendPickerComponent", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DrawerFeature {
    b getCallBackup();

    a getConfig();

    ys.a getDialog();

    zs.b getDownload();

    Es.a getDrawerConnection();

    zs.a getDrawerFileWithAudioDownloader();

    Ds.b getDrawerImagePicker();

    Gs.b getDrawerModuleUtils();

    Es.b getDrawerShare();

    c getDrawerTracker();

    Bs.b getDrawerUserInfo();

    Es.c getDriveShare();

    Ds.c getFriendPickerComponent();

    Cs.a getIntent();

    DrawerRouter getRouter();

    Fs.a getStorageManager();

    xs.a getWarehouseChatLogLoad();

    Bs.c getWarehouseConfig();

    d getWarehouseInfo();

    xs.b getWarehouseLostChatLog();

    Gs.d getWarehouseModuleUtils();

    Es.d getWarehouseShare();
}
