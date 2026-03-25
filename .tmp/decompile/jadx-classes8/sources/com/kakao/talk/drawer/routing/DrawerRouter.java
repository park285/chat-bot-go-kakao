package com.kakao.talk.drawer.routing;

import android.content.Intent;
import com.kakao.talk.drawer.routing.annotation.DrawerDynamicUrl;
import com.kakao.talk.drawer.routing.annotation.DrawerUrlParam;
import kotlin.Metadata;

/* JADX INFO: compiled from: DrawerRouter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0003H'J\b\u0010\u0005\u001a\u00020\u0003H'J\b\u0010\u0006\u001a\u00020\u0003H'J\b\u0010\u0007\u001a\u00020\u0003H'J\b\u0010\b\u001a\u00020\u0003H'J\b\u0010\t\u001a\u00020\u0003H'J\b\u0010\n\u001a\u00020\u0003H'J\b\u0010\u000b\u001a\u00020\u0003H'J\b\u0010\f\u001a\u00020\u0003H'J\b\u0010\r\u001a\u00020\u0003H'J\b\u0010\u000e\u001a\u00020\u0003H'J\b\u0010\u000f\u001a\u00020\u0003H'J\b\u0010\u0010\u001a\u00020\u0003H'J\b\u0010\u0011\u001a\u00020\u0003H'J\b\u0010\u0012\u001a\u00020\u0003H'J\b\u0010\u0013\u001a\u00020\u0003H'J\b\u0010\u0014\u001a\u00020\u0003H'J\b\u0010\u0015\u001a\u00020\u0003H'J\b\u0010\u0016\u001a\u00020\u0003H'J\b\u0010\u0017\u001a\u00020\u0003H'J\b\u0010\u0018\u001a\u00020\u0003H'J\b\u0010\u0019\u001a\u00020\u0003H'J8\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$H'¨\u0006%"}, d2 = {"Lcom/kakao/talk/drawer/routing/DrawerRouter;", "", "getSubscriptionIntentFromFreeBackupPopup", "Landroid/content/Intent;", "getSubscriptionIntentFromFreeBackupLink", "getSubscriptionIntentFromHome", "getSubscriptionIntentFromSettings", "getSubscriptionIntentFromSignupTms", "getSubscriptionDetailIntentFromSetting", "getResubscriptionIntentFromSuspendedSetting", "getSubscriptionDetailIntentFromProfile", "getResubscriptionIntentFromSuspendedProfile", "getProductListIntent", "getUpgradeIntent", "getUpgradeIntentFromSettings", "getSubscriptionIntentForExpiredMedia", "getSubscriptionIntentForExpiredChatLog", "getSubscriptionIntentForChatExportSuspended", "getSubscriptionIntentForChatExportFree", "getSubscriptionIntentForAutoStorage", "getSettingStorageDeleteAll", "getSettingStorageDeleteChatRoom", "getSettingStorageLink", "getSettingStorageChatRoomLink", "getTeamChatDataLink", "getTeamChatLink", "getDynamicIntent", "target", "Lcom/kakao/talk/drawer/routing/DrawerURLTarget;", "src", "Lcom/kakao/talk/drawer/routing/DrawerURLSource;", "ch", "Lcom/kakao/talk/drawer/routing/DrawerURLChannel;", "obj", "Lcom/kakao/talk/drawer/routing/DrawerURLObject;", "type", "Lcom/kakao/talk/drawer/routing/DrawerURLType;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DrawerRouter {

    /* JADX INFO: compiled from: DrawerRouter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ Intent a(DrawerRouter drawerRouter, DrawerURLTarget drawerURLTarget, DrawerURLSource drawerURLSource, DrawerURLChannel drawerURLChannel, DrawerURLObject drawerURLObject, DrawerURLType drawerURLType, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDynamicIntent");
            }
            if ((i & 2) != 0) {
                drawerURLSource = DrawerURLSource.NOT_USED;
            }
            DrawerURLSource drawerURLSource2 = drawerURLSource;
            if ((i & 4) != 0) {
                drawerURLChannel = DrawerURLChannel.NOT_USED;
            }
            DrawerURLChannel drawerURLChannel2 = drawerURLChannel;
            if ((i & 8) != 0) {
                drawerURLObject = DrawerURLObject.NOT_USED;
            }
            DrawerURLObject drawerURLObject2 = drawerURLObject;
            if ((i & 16) != 0) {
                drawerURLType = DrawerURLType.NOT_USED;
            }
            return drawerRouter.getDynamicIntent(drawerURLTarget, drawerURLSource2, drawerURLChannel2, drawerURLObject2, drawerURLType);
        }
    }

    @DrawerDynamicUrl
    Intent getDynamicIntent(DrawerURLTarget target, DrawerURLSource src, DrawerURLChannel ch, DrawerURLObject obj, DrawerURLType type);

    @DrawerUrlParam(ch = DrawerURLChannel.DATA_INFO, obj = DrawerURLObject.BTN, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.ENOUGH)
    Intent getProductListIntent();

    @DrawerUrlParam(ch = DrawerURLChannel.DRIVE_PROFILE, obj = DrawerURLObject.BTN_SUSPENDED, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getResubscriptionIntentFromSuspendedProfile();

    @DrawerUrlParam(ch = DrawerURLChannel.DRIVE_SUB_INFO, obj = DrawerURLObject.BTN_SUSPENDED, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getResubscriptionIntentFromSuspendedSetting();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING_STORAGE_CHATROOM, obj = DrawerURLObject.LINK, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.STORAGE)
    Intent getSettingStorageChatRoomLink();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING_STORAGE_DELETE_ALL, obj = DrawerURLObject.BTN, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.STORAGE)
    Intent getSettingStorageDeleteAll();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING_STORAGE_DELETE_CHATROOM, obj = DrawerURLObject.BTN, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.STORAGE)
    Intent getSettingStorageDeleteChatRoom();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING_STORAGE, obj = DrawerURLObject.LINK, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.STORAGE)
    Intent getSettingStorageLink();

    @DrawerUrlParam(ch = DrawerURLChannel.DRIVE_PROFILE, obj = DrawerURLObject.MENU_PAID, target = DrawerURLTarget.SUBSCRIPTION, type = DrawerURLType.NOT_USED)
    Intent getSubscriptionDetailIntentFromProfile();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING_SUB_INFO, obj = DrawerURLObject.MENU_PAID, target = DrawerURLTarget.SUBSCRIPTION, type = DrawerURLType.NOT_USED)
    Intent getSubscriptionDetailIntentFromSetting();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING_AUTO_STORAGE, obj = DrawerURLObject.BTN, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.STORAGE)
    Intent getSubscriptionIntentForAutoStorage();

    @DrawerUrlParam(ch = DrawerURLChannel.CHAT_SETTING_EXPORTS, obj = DrawerURLObject.BTN_FREE, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getSubscriptionIntentForChatExportFree();

    @DrawerUrlParam(ch = DrawerURLChannel.CHAT_SETTING_EXPORTS, obj = DrawerURLObject.BTN_SUSPENDED, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getSubscriptionIntentForChatExportSuspended();

    @DrawerUrlParam(ch = DrawerURLChannel.MESSAGE_MORE, obj = DrawerURLObject.BTN_INACTIVE, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getSubscriptionIntentForExpiredChatLog();

    @DrawerUrlParam(ch = DrawerURLChannel.MEDIA_EXP_MORE, obj = DrawerURLObject.BTN_INACTIVE, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getSubscriptionIntentForExpiredMedia();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING, obj = DrawerURLObject.LINK, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.BACKUP)
    Intent getSubscriptionIntentFromFreeBackupLink();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING, obj = DrawerURLObject.POPUP, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getSubscriptionIntentFromFreeBackupPopup();

    @DrawerUrlParam(ch = DrawerURLChannel.HOME_MORE, obj = DrawerURLObject.BTN, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.BACKUP)
    Intent getSubscriptionIntentFromHome();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING, obj = DrawerURLObject.MENU, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.BACKUP)
    Intent getSubscriptionIntentFromSettings();

    @DrawerUrlParam(ch = DrawerURLChannel.SIGNUP_TMS, obj = DrawerURLObject.BTN, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getSubscriptionIntentFromSignupTms();

    @DrawerUrlParam(ch = DrawerURLChannel.TEAMCHAT_DATA, obj = DrawerURLObject.LINK_FREE, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getTeamChatDataLink();

    @DrawerUrlParam(ch = DrawerURLChannel.TEAMCHAT_MEMBER, obj = DrawerURLObject.LINK, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.GENERAL)
    Intent getTeamChatLink();

    @DrawerUrlParam(ch = DrawerURLChannel.DATA_INFO, obj = DrawerURLObject.BTN, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.CHANGE)
    Intent getUpgradeIntent();

    @DrawerUrlParam(ch = DrawerURLChannel.SETTING_PAID, obj = DrawerURLObject.LINK, target = DrawerURLTarget.PRODUCT, type = DrawerURLType.FULL)
    Intent getUpgradeIntentFromSettings();
}
