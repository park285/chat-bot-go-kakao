package uy0;

import Au.F;
import Cs.a;
import Gu.DrawerNavigateReferrer;
import Gu.DrawerSubscriptionReferrer;
import Gu.c;
import Gu.e;
import Xd.n;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.kakao.talk.drawer.error.DrawerModuleLoadFailedNoticeActivity;
import com.kakao.talk.drawer.model.DrawerMeta;
import com.kakao.talk.drawer.repository.DrawerQuery;
import com.kakao.talk.drawer.routing.DrawerURLObject;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.model.WarehouseMeta;
import com.kakao.talk.drawer.warehouse.model.WarehouseQuery;
import java.util.List;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: compiled from: DummyDrawerIntent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+JG\u00105\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020#H\u0016¢\u0006\u0004\b5\u00106J?\u00107\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020#H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u00020.H\u0016¢\u0006\u0004\b:\u0010;JG\u0010C\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020<2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u00101\u001a\u0002002\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJG\u0010E\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020<2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u00101\u001a\u0002002\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010AH\u0016¢\u0006\u0004\bE\u0010DJ/\u0010H\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010G\u001a\u00020F2\u0006\u00109\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020#H\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010O\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bO\u0010NJ\u001f\u0010Q\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010RJ'\u0010W\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\bY\u0010(J\u001f\u0010[\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020.H\u0016¢\u0006\u0004\b[\u0010;J\u001f\u0010\\\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020.H\u0016¢\u0006\u0004\b\\\u0010;J)\u0010^\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020.2\b\u0010\u0007\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b^\u0010_J-\u0010a\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010V\u001a\u00020U2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020.0AH\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00132\u0006\u0010c\u001a\u00020#H\u0016¢\u0006\u0004\bd\u0010eJ\u001f\u0010f\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bf\u0010NJ\u001f\u0010g\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bg\u0010hJ\u001f\u0010i\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bi\u0010hJ\u001f\u0010k\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020jH\u0016¢\u0006\u0004\bk\u0010lJ9\u0010r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u00020.2\b\u0010n\u001a\u0004\u0018\u00010m2\u0006\u0010o\u001a\u00020\u00132\u0006\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\br\u0010sJ\u001f\u0010t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u00020.H\u0016¢\u0006\u0004\bt\u0010;J\u001f\u0010v\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010u\u001a\u00020#H\u0016¢\u0006\u0004\bv\u0010&J\u001f\u0010x\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010w\u001a\u00020#H\u0016¢\u0006\u0004\bx\u0010&J\u0017\u0010y\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\by\u0010(J'\u0010{\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020.2\u0006\u0010z\u001a\u00020#H\u0016¢\u0006\u0004\b{\u0010|J'\u0010}\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b}\u0010\u0016J.\u0010\u0080\u0001\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u0002040~H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J$\u0010\u0084\u0001\u001a\u0002042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0086\u0001"}, d2 = {"LAs/f;", "LCs/a;", "<init>", "()V", "Landroid/content/Context;", "context", "LGu/b;", "referrer", "Lcom/kakao/talk/drawer/model/DrawerMeta;", "drawerMeta", "Landroid/content/Intent;", "n", "(Landroid/content/Context;LGu/b;Lcom/kakao/talk/drawer/model/DrawerMeta;)Landroid/content/Intent;", "LGu/a;", "y", "(Landroid/content/Context;LGu/a;)Landroid/content/Intent;", "entryPointReferer", "K", "(Landroid/content/Context;Lcom/kakao/talk/drawer/model/DrawerMeta;LGu/a;)Landroid/content/Intent;", "", "skipNavigateToHome", "z", "(Landroid/content/Context;LGu/a;Z)Landroid/content/Intent;", "A", "Landroid/net/Uri;", "uri", "x", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "m", "P", "(Landroid/net/Uri;)Z", "Landroid/app/Activity;", "activity", "a", "(Landroid/app/Activity;)Z", "", "parentFolderId", "E", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "r", "(Landroid/content/Context;)Landroid/content/Intent;", "LXd/n;", "N", "()LXd/n;", "Lcom/kakao/talk/drawer/repository/DrawerQuery;", "query", "", "key", "", "childPosition", "hasDrawer", "browserReferer", "", "F", "(Landroid/content/Context;Lcom/kakao/talk/drawer/repository/DrawerQuery;Lcom/kakao/talk/drawer/model/DrawerMeta;JIZLjava/lang/String;)V", "D", "(Landroid/content/Context;Lcom/kakao/talk/drawer/repository/DrawerQuery;Lcom/kakao/talk/drawer/model/DrawerMeta;JZLjava/lang/String;)V", "chatRoomId", "p", "(Landroid/content/Context;J)Landroid/content/Intent;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseMeta;", "warehouseMeta", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "warehouseKey", "", "selectedItems", "L", "(Landroid/content/Context;Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery;Lcom/kakao/talk/drawer/warehouse/model/WarehouseMeta;Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;ILjava/util/List;)Landroid/content/Intent;", "c", "LAu/F;", "type", "e", "(Landroid/content/Context;LAu/F;JLjava/lang/String;)V", "intent", "g", "(Landroid/content/Context;Landroid/content/Intent;)V", "t", "(Landroid/content/Context;Landroid/net/Uri;)V", "B", "quickChat", "I", "(Landroid/content/Context;Z)Landroid/content/Intent;", "", "members", "Lhp/t;", "chatRoom", "f", "(Landroid/content/Context;[JLhp/t;)Landroid/content/Intent;", "o", "chatId", "k", "i", "LGu/e;", "h", "(Landroid/content/Context;JLGu/e;)Landroid/content/Intent;", "selectedFriendIds", "G", "(Landroid/content/Context;Lhp/t;Ljava/util/List;)Landroid/content/Intent;", "path", "J", "(Ljava/lang/String;)Z", "w", "d", "(Landroid/content/Context;Landroid/net/Uri;)Z", "q", "LGu/d;", "j", "(Landroid/content/Context;LGu/d;)V", "Ljp/a;", "chatRoomType", "isBot", "LGu/c;", "entryPoint", "u", "(Landroid/content/Context;JLjp/a;ZLGu/c;)Landroid/content/Intent;", "s", "scheme", "H", "url", "C", "b", "chatRoomTitle", "M", "(Landroid/content/Context;JLjava/lang/String;)V", "l", "Lkotlin/Function1;", "trackMeta", "v", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "Lcom/kakao/talk/drawer/routing/DrawerURLObject;", "obj", "O", "(Landroid/content/Context;Lcom/kakao/talk/drawer/routing/DrawerURLObject;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements a {
    public static final f a = new f();

    @Override // Cs.a
    public Intent A(Context context, Gu.a referrer, boolean skipNavigateToHome) {
        Intrinsics.j(context, "context");
        Intrinsics.j(referrer, "referrer");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public void B(Context context, Uri uri) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public Intent C(Context context, String url) {
        Intrinsics.j(context, "context");
        Intrinsics.j(url, "url");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public void D(Context context, DrawerQuery query, DrawerMeta drawerMeta, long key, boolean hasDrawer, String browserReferer) {
        Intrinsics.j(context, "context");
        Intrinsics.j(query, "query");
        Intrinsics.j(drawerMeta, "drawerMeta");
        Intrinsics.j(browserReferer, "browserReferer");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public Intent E(Context context, String parentFolderId) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public void F(Context context, DrawerQuery query, DrawerMeta drawerMeta, long key, int childPosition, boolean hasDrawer, String browserReferer) {
        Intrinsics.j(context, "context");
        Intrinsics.j(query, "query");
        Intrinsics.j(drawerMeta, "drawerMeta");
        Intrinsics.j(browserReferer, "browserReferer");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public Intent G(Context context, C2730t chatRoom, List<Long> selectedFriendIds) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(selectedFriendIds, "selectedFriendIds");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent H(Context context, String scheme) {
        Intrinsics.j(context, "context");
        Intrinsics.j(scheme, "scheme");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent I(Context context, boolean quickChat) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public boolean J(String path) {
        Intrinsics.j(path, "path");
        return false;
    }

    @Override // Cs.a
    public Intent K(Context context, DrawerMeta drawerMeta, Gu.a entryPointReferer) {
        Intrinsics.j(context, "context");
        Intrinsics.j(drawerMeta, "drawerMeta");
        Intrinsics.j(entryPointReferer, "entryPointReferer");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent L(Context context, WarehouseQuery query, WarehouseMeta warehouseMeta, WarehouseKey warehouseKey, int childPosition, List<Long> selectedItems) {
        Intrinsics.j(context, "context");
        Intrinsics.j(query, "query");
        Intrinsics.j(warehouseMeta, "warehouseMeta");
        Intrinsics.j(warehouseKey, "warehouseKey");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public void M(Context context, long chatId, String chatRoomTitle) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chatRoomTitle, "chatRoomTitle");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public n N() {
        throw new UnsupportedOperationException("DummyIntent does not support getDrawerRestoreFragment() method.");
    }

    @Override // Cs.a
    public void O(Context context, DrawerURLObject obj) {
        Intrinsics.j(context, "context");
        Intrinsics.j(obj, "obj");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public boolean P(Uri uri) {
        Intrinsics.j(uri, "uri");
        return false;
    }

    @Override // Cs.a
    public boolean a(Activity activity) {
        return false;
    }

    @Override // Cs.a
    public Intent b(Context context) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent c(Context context, WarehouseQuery query, WarehouseMeta warehouseMeta, WarehouseKey warehouseKey, int childPosition, List<Long> selectedItems) {
        Intrinsics.j(context, "context");
        Intrinsics.j(query, "query");
        Intrinsics.j(warehouseMeta, "warehouseMeta");
        Intrinsics.j(warehouseKey, "warehouseKey");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public boolean d(Context context, Uri uri) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
        return false;
    }

    @Override // Cs.a
    public void e(Context context, F type, long chatRoomId, String referrer) {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(referrer, "referrer");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public Intent f(Context context, long[] members, C2730t chatRoom) {
        Intrinsics.j(context, "context");
        Intrinsics.j(members, "members");
        Intrinsics.j(chatRoom, "chatRoom");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public void g(Context context, Intent intent) {
        Intrinsics.j(context, "context");
        Intrinsics.j(intent, "intent");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public Intent h(Context context, long chatId, e referrer) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent i(Context context, long chatId) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public void j(Context context, DrawerSubscriptionReferrer referrer) {
        Intrinsics.j(context, "context");
        Intrinsics.j(referrer, "referrer");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public Intent k(Context context, long chatId) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent l(Context context, Gu.a referrer, boolean skipNavigateToHome) {
        Intrinsics.j(context, "context");
        Intrinsics.j(referrer, "referrer");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent m(Context context, Uri uri) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent n(Context context, DrawerNavigateReferrer referrer, DrawerMeta drawerMeta) {
        Intrinsics.j(context, "context");
        Intrinsics.j(referrer, "referrer");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent o(Context context) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent p(Context context, long chatRoomId) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public boolean q(Context context, Uri uri) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
        return false;
    }

    @Override // Cs.a
    public Intent r(Context context) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent s(Context context, long chatRoomId) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public void t(Context context, Uri uri) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public Intent u(Context context, long chatRoomId, EnumC2843a chatRoomType, boolean isBot, c entryPoint) {
        Intrinsics.j(context, "context");
        Intrinsics.j(entryPoint, "entryPoint");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public void v(Context context, Function1<? super String, Unit> trackMeta) {
        Intrinsics.j(context, "context");
        Intrinsics.j(trackMeta, "trackMeta");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public void w(Context context, Uri uri) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        context.startActivity(DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context));
    }

    @Override // Cs.a
    public Intent x(Context context, Uri uri) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent y(Context context, Gu.a referrer) {
        Intrinsics.j(context, "context");
        Intrinsics.j(referrer, "referrer");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }

    @Override // Cs.a
    public Intent z(Context context, Gu.a referrer, boolean skipNavigateToHome) {
        Intrinsics.j(context, "context");
        Intrinsics.j(referrer, "referrer");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }
}
