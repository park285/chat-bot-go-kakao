package Cs;

import Au.F;
import Gu.DrawerNavigateReferrer;
import Gu.DrawerSubscriptionReferrer;
import Gu.c;
import Gu.e;
import Xd.n;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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
import ry0.C2730t;

/* JADX INFO: compiled from: IDrawerIntent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010!H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H&¢\u0006\u0004\b(\u0010)JK\u00103\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020!H&¢\u0006\u0004\b3\u00104JA\u00105\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\b\b\u0002\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020!H&¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00107\u001a\u00020,H&¢\u0006\u0004\b8\u00109JK\u0010A\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020:2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\b\b\u0002\u0010/\u001a\u00020.2\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010?H&¢\u0006\u0004\bA\u0010BJK\u0010C\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020:2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\b\b\u0002\u0010/\u001a\u00020.2\u0010\b\u0002\u0010@\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010?H&¢\u0006\u0004\bC\u0010BJ1\u0010F\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010E\u001a\u00020D2\u0006\u00107\u001a\u00020,2\b\b\u0002\u0010\u0005\u001a\u00020!H&¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\bH&¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\bM\u0010LJ\u001f\u0010O\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u0011H&¢\u0006\u0004\bO\u0010PJ'\u0010U\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010R\u001a\u00020Q2\u0006\u0010T\u001a\u00020SH&¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bW\u0010&J\u001f\u0010Y\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010X\u001a\u00020,H&¢\u0006\u0004\bY\u00109J\u001f\u0010Z\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010X\u001a\u00020,H&¢\u0006\u0004\bZ\u00109J+\u0010\\\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010X\u001a\u00020,2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010[H&¢\u0006\u0004\b\\\u0010]J-\u0010_\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010T\u001a\u00020S2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020,0?H&¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020\u00112\u0006\u0010a\u001a\u00020!H&¢\u0006\u0004\bb\u0010cJ\u001f\u0010d\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\bd\u0010LJ\u001f\u0010e\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\be\u0010fJ\u001f\u0010g\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\bg\u0010fJ\u001f\u0010i\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020hH&¢\u0006\u0004\bi\u0010jJ;\u0010p\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00107\u001a\u00020,2\b\u0010l\u001a\u0004\u0018\u00010k2\u0006\u0010m\u001a\u00020\u00112\b\b\u0002\u0010o\u001a\u00020nH&¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00107\u001a\u00020,H&¢\u0006\u0004\br\u00109J\u001f\u0010t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010s\u001a\u00020!H&¢\u0006\u0004\bt\u0010$J\u001f\u0010v\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010u\u001a\u00020!H&¢\u0006\u0004\bv\u0010$J\u0017\u0010w\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\bw\u0010&J'\u0010y\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010X\u001a\u00020,2\u0006\u0010x\u001a\u00020!H&¢\u0006\u0004\by\u0010zJ+\u0010{\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b{\u0010\u0014J+\u0010~\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010}\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u0002020|H&¢\u0006\u0004\b~\u0010\u007fJ$\u0010\u0082\u0001\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H&¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0084\u0001"}, d2 = {"LCs/a;", "", "Landroid/content/Context;", "context", "LGu/b;", "referrer", "Lcom/kakao/talk/drawer/model/DrawerMeta;", "drawerMeta", "Landroid/content/Intent;", "n", "(Landroid/content/Context;LGu/b;Lcom/kakao/talk/drawer/model/DrawerMeta;)Landroid/content/Intent;", "LGu/a;", "y", "(Landroid/content/Context;LGu/a;)Landroid/content/Intent;", "entryPointReferer", "K", "(Landroid/content/Context;Lcom/kakao/talk/drawer/model/DrawerMeta;LGu/a;)Landroid/content/Intent;", "", "skipNavigateToHome", "z", "(Landroid/content/Context;LGu/a;Z)Landroid/content/Intent;", "A", "Landroid/net/Uri;", "uri", "x", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "m", "P", "(Landroid/net/Uri;)Z", "Landroid/app/Activity;", "activity", "a", "(Landroid/app/Activity;)Z", "", "parentFolderId", "E", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "r", "(Landroid/content/Context;)Landroid/content/Intent;", "LXd/n;", "N", "()LXd/n;", "Lcom/kakao/talk/drawer/repository/DrawerQuery;", "query", "", "key", "", "childPosition", "hasDrawer", "browserReferer", "", "F", "(Landroid/content/Context;Lcom/kakao/talk/drawer/repository/DrawerQuery;Lcom/kakao/talk/drawer/model/DrawerMeta;JIZLjava/lang/String;)V", "D", "(Landroid/content/Context;Lcom/kakao/talk/drawer/repository/DrawerQuery;Lcom/kakao/talk/drawer/model/DrawerMeta;JZLjava/lang/String;)V", "chatRoomId", "p", "(Landroid/content/Context;J)Landroid/content/Intent;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseMeta;", "warehouseMeta", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;", "warehouseKey", "", "selectedItems", "L", "(Landroid/content/Context;Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery;Lcom/kakao/talk/drawer/warehouse/model/WarehouseMeta;Lcom/kakao/talk/drawer/warehouse/model/WarehouseKey;ILjava/util/List;)Landroid/content/Intent;", "c", "LAu/F;", "type", "e", "(Landroid/content/Context;LAu/F;JLjava/lang/String;)V", "intent", "g", "(Landroid/content/Context;Landroid/content/Intent;)V", "B", "(Landroid/content/Context;Landroid/net/Uri;)V", "t", "quickChat", "I", "(Landroid/content/Context;Z)Landroid/content/Intent;", "", "members", "Lhp/t;", "chatRoom", "f", "(Landroid/content/Context;[JLhp/t;)Landroid/content/Intent;", "o", "chatId", "k", "i", "LGu/e;", "h", "(Landroid/content/Context;JLGu/e;)Landroid/content/Intent;", "selectedFriendIds", "G", "(Landroid/content/Context;Lhp/t;Ljava/util/List;)Landroid/content/Intent;", "path", "J", "(Ljava/lang/String;)Z", "w", "d", "(Landroid/content/Context;Landroid/net/Uri;)Z", "q", "LGu/d;", "j", "(Landroid/content/Context;LGu/d;)V", "Ljp/a;", "chatRoomType", "isBot", "LGu/c;", "entryPoint", "u", "(Landroid/content/Context;JLjp/a;ZLGu/c;)Landroid/content/Intent;", "s", "scheme", "H", "url", "C", "b", "chatRoomTitle", "M", "(Landroid/content/Context;JLjava/lang/String;)V", "l", "Lkotlin/Function1;", "trackMeta", "v", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "Lcom/kakao/talk/drawer/routing/DrawerURLObject;", "obj", "O", "(Landroid/content/Context;Lcom/kakao/talk/drawer/routing/DrawerURLObject;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: Cs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IDrawerIntent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0010a {
        public static /* synthetic */ Intent a(a aVar, Context context, Gu.a aVar2, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDrawerBackupActivity");
            }
            if ((i & 2) != 0) {
                aVar2 = Gu.a.Etc;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return aVar.z(context, aVar2, z);
        }

        public static /* synthetic */ Intent b(a aVar, Context context, Gu.a aVar2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDrawerHomeActivity");
            }
            if ((i & 2) != 0) {
                aVar2 = Gu.a.Etc;
            }
            return aVar.y(context, aVar2);
        }

        public static /* synthetic */ Intent c(a aVar, Context context, Gu.a aVar2, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDrawerStartActivityIntent");
            }
            if ((i & 2) != 0) {
                aVar2 = Gu.a.Etc;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return aVar.l(context, aVar2, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent d(a aVar, Context context, WarehouseQuery warehouseQuery, WarehouseMeta warehouseMeta, WarehouseKey warehouseKey, int i, List list, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWarehouseFileViewActivity");
            }
            if ((i2 & 16) != 0) {
                i = 0;
            }
            int i3 = i;
            if ((i2 & 32) != 0) {
                list = null;
            }
            return aVar.c(context, warehouseQuery, warehouseMeta, warehouseKey, i3, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent e(a aVar, Context context, WarehouseQuery warehouseQuery, WarehouseMeta warehouseMeta, WarehouseKey warehouseKey, int i, List list, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWarehouseMediaViewActivity");
            }
            if ((i2 & 16) != 0) {
                i = 0;
            }
            int i3 = i;
            if ((i2 & 32) != 0) {
                list = null;
            }
            return aVar.L(context, warehouseQuery, warehouseMeta, warehouseKey, i3, list);
        }

        public static /* synthetic */ Intent f(a aVar, Context context, long j, e eVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWarehouseSettingActivity");
            }
            if ((i & 4) != 0) {
                eVar = null;
            }
            return aVar.h(context, j, eVar);
        }

        public static /* synthetic */ void g(a aVar, Context context, F f, long j, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startDrawerActivity");
            }
            if ((i & 8) != 0) {
                str = "s";
            }
            aVar.e(context, f, j, str);
        }
    }

    Intent A(Context context, Gu.a referrer, boolean skipNavigateToHome);

    void B(Context context, Uri uri);

    Intent C(Context context, String url);

    void D(Context context, DrawerQuery query, DrawerMeta drawerMeta, long key, boolean hasDrawer, String browserReferer);

    Intent E(Context context, String parentFolderId);

    void F(Context context, DrawerQuery query, DrawerMeta drawerMeta, long key, int childPosition, boolean hasDrawer, String browserReferer);

    Intent G(Context context, C2730t chatRoom, List<Long> selectedFriendIds);

    Intent H(Context context, String scheme);

    Intent I(Context context, boolean quickChat);

    boolean J(String path);

    Intent K(Context context, DrawerMeta drawerMeta, Gu.a entryPointReferer);

    Intent L(Context context, WarehouseQuery query, WarehouseMeta warehouseMeta, WarehouseKey warehouseKey, int childPosition, List<Long> selectedItems);

    void M(Context context, long chatId, String chatRoomTitle);

    n N();

    void O(Context context, DrawerURLObject obj);

    boolean P(Uri uri);

    boolean a(Activity activity);

    Intent b(Context context);

    Intent c(Context context, WarehouseQuery query, WarehouseMeta warehouseMeta, WarehouseKey warehouseKey, int childPosition, List<Long> selectedItems);

    boolean d(Context context, Uri uri);

    void e(Context context, F type, long chatRoomId, String referrer);

    Intent f(Context context, long[] members, C2730t chatRoom);

    void g(Context context, Intent intent);

    Intent h(Context context, long chatId, e referrer);

    Intent i(Context context, long chatId);

    void j(Context context, DrawerSubscriptionReferrer referrer);

    Intent k(Context context, long chatId);

    Intent l(Context context, Gu.a referrer, boolean skipNavigateToHome);

    Intent m(Context context, Uri uri);

    Intent n(Context context, DrawerNavigateReferrer referrer, DrawerMeta drawerMeta);

    Intent o(Context context);

    Intent p(Context context, long chatRoomId);

    boolean q(Context context, Uri uri);

    Intent r(Context context);

    Intent s(Context context, long chatRoomId);

    void t(Context context, Uri uri);

    Intent u(Context context, long chatRoomId, EnumC2843a chatRoomType, boolean isBot, c entryPoint);

    void v(Context context, Function1<? super String, Unit> trackMeta);

    void w(Context context, Uri uri);

    Intent x(Context context, Uri uri);

    Intent y(Context context, Gu.a referrer);

    Intent z(Context context, Gu.a referrer, boolean skipNavigateToHome);
}
