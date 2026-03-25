package uy0;

import android.content.Context;
import android.content.Intent;
import com.kakao.talk.drawer.error.DrawerModuleLoadFailedNoticeActivity;
import com.kakao.talk.drawer.routing.DrawerRouter;
import com.kakao.talk.drawer.routing.DrawerURLChannel;
import com.kakao.talk.drawer.routing.DrawerURLObject;
import com.kakao.talk.drawer.routing.DrawerURLSource;
import com.kakao.talk.drawer.routing.DrawerURLTarget;
import com.kakao.talk.drawer.routing.DrawerURLType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DummyDrawerRouter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\bJ\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\bJ\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\bJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\bJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ7\u0010)\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"LAs/h;", "Lcom/kakao/talk/drawer/routing/DrawerRouter;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/content/Intent;", "getSubscriptionIntentFromFreeBackupPopup", "()Landroid/content/Intent;", "getSubscriptionIntentFromFreeBackupLink", "getSubscriptionIntentFromHome", "getSubscriptionIntentFromSettings", "getSubscriptionIntentFromSignupTms", "getSubscriptionDetailIntentFromSetting", "getResubscriptionIntentFromSuspendedSetting", "getSubscriptionDetailIntentFromProfile", "getResubscriptionIntentFromSuspendedProfile", "getProductListIntent", "getUpgradeIntent", "getUpgradeIntentFromSettings", "getSubscriptionIntentForExpiredMedia", "getSubscriptionIntentForExpiredChatLog", "getSubscriptionIntentForChatExportSuspended", "getSubscriptionIntentForChatExportFree", "getSubscriptionIntentForAutoStorage", "getSettingStorageDeleteAll", "getSettingStorageDeleteChatRoom", "getSettingStorageLink", "getSettingStorageChatRoomLink", "getTeamChatDataLink", "getTeamChatLink", "Lcom/kakao/talk/drawer/routing/DrawerURLTarget;", "target", "Lcom/kakao/talk/drawer/routing/DrawerURLSource;", "src", "Lcom/kakao/talk/drawer/routing/DrawerURLChannel;", "ch", "Lcom/kakao/talk/drawer/routing/DrawerURLObject;", "obj", "Lcom/kakao/talk/drawer/routing/DrawerURLType;", "type", "getDynamicIntent", "(Lcom/kakao/talk/drawer/routing/DrawerURLTarget;Lcom/kakao/talk/drawer/routing/DrawerURLSource;Lcom/kakao/talk/drawer/routing/DrawerURLChannel;Lcom/kakao/talk/drawer/routing/DrawerURLObject;Lcom/kakao/talk/drawer/routing/DrawerURLType;)Landroid/content/Intent;", "a", "Landroid/content/Context;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h implements DrawerRouter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public h(Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
    }

    public final Intent a() {
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(this.context);
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getDynamicIntent(DrawerURLTarget target, DrawerURLSource src, DrawerURLChannel ch, DrawerURLObject obj, DrawerURLType type) {
        Intrinsics.j(target, "target");
        Intrinsics.j(src, "src");
        Intrinsics.j(ch, "ch");
        Intrinsics.j(obj, "obj");
        Intrinsics.j(type, "type");
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getProductListIntent() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getResubscriptionIntentFromSuspendedProfile() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getResubscriptionIntentFromSuspendedSetting() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSettingStorageChatRoomLink() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSettingStorageDeleteAll() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSettingStorageDeleteChatRoom() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSettingStorageLink() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionDetailIntentFromProfile() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionDetailIntentFromSetting() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentForAutoStorage() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentForChatExportFree() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentForChatExportSuspended() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentForExpiredChatLog() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentForExpiredMedia() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentFromFreeBackupLink() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentFromFreeBackupPopup() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentFromHome() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentFromSettings() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getSubscriptionIntentFromSignupTms() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getTeamChatDataLink() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getTeamChatLink() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getUpgradeIntent() {
        return a();
    }

    @Override // com.kakao.talk.drawer.routing.DrawerRouter
    public Intent getUpgradeIntentFromSettings() {
        return a();
    }
}
