package com.kakao.talk.finder.contract;

import RA.c0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.kakao.talk.activity.main.MainTabPagerAdapter;
import com.kakao.talk.log.noncrash.DFMNonCrashException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import qi.c;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.K;

/* JADX INFO: compiled from: FinderModuleFacade.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 52\u00020\u0001:\u00015J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\t\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0011H¦@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0013H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H&¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0013H&¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0013H&¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u0013H&¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020 H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H&¢\u0006\u0004\b&\u0010\u0017J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0011H&¢\u0006\u0004\b(\u0010\u0015J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010\u0017J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J%\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u0001012\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H&¢\u0006\u0004\b2\u00103R\u0014\u00104\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0017¨\u00066"}, d2 = {"Lcom/kakao/talk/finder/contract/FinderModuleFacade;", "", "Landroid/content/Context;", "context", "Lcom/kakao/talk/activity/main/MainTabPagerAdapter$a;", "tabType", "", "t", "Landroid/content/Intent;", "getFinderHomeActivityIntent", "(Landroid/content/Context;Lcom/kakao/talk/activity/main/MainTabPagerAdapter$a;Ljava/lang/String;)Landroid/content/Intent;", "Landroid/net/Uri;", "uri", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "getFinderMessageSettingIntent", "getChatLogSearchSettingActivityIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "", "historyAvailable", "", "updateHistorySave", "(Z)V", "getSearchDBMigrationRunning", "()Z", "getHistoryAutoSaveModeUseCase", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireMigration", "()V", "clearAll", "clearPref", "clearDB", "clearAndResetMessageSearch", "", "getPrefChatLogSearchDaoSize", "()J", "size", "setPrefChatLogSearchDaoSize", "(J)V", "getChatLogSearchSettingBadge", "show", "setChatLogSearchSettingBadge", "getFinderToolbarBadge", "Lpi/a;", "friendPickerFeature", "()Lpi/a;", "LRA/c0;", "getAllVisibleFriendsFlowUseCase", "Lry0/K;", "coroutineDispatcher", "Lqi/c;", "friendPickerItemFactory", "(LRA/c0;Lry0/K;)Lqi/c;", "isModuleLoaded", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FinderModuleFacade {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.d;

    /* JADX INFO: renamed from: com.kakao.talk.finder.contract.FinderModuleFacade$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FinderModuleFacade.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/finder/contract/FinderModuleFacade$a;", "LYu0/a;", "Lcom/kakao/talk/finder/contract/FinderModuleFacade;", "<init>", "()V", "Landroid/content/Context;", "context", "f", "(Landroid/content/Context;)Lcom/kakao/talk/finder/contract/FinderModuleFacade;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion extends Yu0.a<FinderModuleFacade> {
        public static final /* synthetic */ Companion d = new Companion();

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public FinderModuleFacade d(Context context) {
            Intrinsics.j(context, "context");
            try {
                return (FinderModuleFacade) d.e(context, "com.kakao.talk.finder.FinderModuleFacadeFactory");
            } catch (Throwable th) {
                InterfaceC1569i.a.a(C1560c.a.j(), new DFMNonCrashException("Can't load FinderModule", th), null, 2, null);
                return new OM.a(context);
            }
        }
    }

    void clearAll();

    void clearAndResetMessageSearch();

    void clearDB();

    void clearPref();

    pi.a friendPickerFeature();

    c<?> friendPickerItemFactory(c0 getAllVisibleFriendsFlowUseCase, K coroutineDispatcher);

    Intent getChatLogSearchSettingActivityIntent(Context context);

    boolean getChatLogSearchSettingBadge();

    Intent getFinderHomeActivityIntent(Context context, Uri uri);

    Intent getFinderHomeActivityIntent(Context context, MainTabPagerAdapter.a tabType, String t);

    Intent getFinderMessageSettingIntent(Context context, Uri uri);

    boolean getFinderToolbarBadge();

    Object getHistoryAutoSaveModeUseCase(Continuation<? super Boolean> continuation);

    long getPrefChatLogSearchDaoSize();

    boolean getSearchDBMigrationRunning();

    boolean isModuleLoaded();

    void requireMigration();

    void setChatLogSearchSettingBadge(boolean show);

    void setPrefChatLogSearchDaoSize(long size);

    void updateHistorySave(boolean historyAvailable);
}
