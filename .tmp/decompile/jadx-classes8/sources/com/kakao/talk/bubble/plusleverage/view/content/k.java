package com.kakao.talk.bubble.plusleverage.view.content;

import EU.C;
import FU.K;
import FU.a;
import GU.H;
import GU.I;
import GU.J;
import GU.b;
import L00.Y0;
import Sz0.t;
import an.C1582d;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import cT.e0;
import com.kakao.talk.activity.chatroom.ChatRoomHolderActivity;
import com.kakao.talk.activity.main.MainActivity;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButton;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusImageTitle;
import com.kakao.talk.bubble.plusleverage.model.component.PlusItemList;
import com.kakao.talk.bubble.plusleverage.model.component.PlusItemListSummary;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusProfile;
import com.kakao.talk.bubble.plusleverage.model.component.PlusSocial;
import com.kakao.talk.bubble.plusleverage.model.component.PlusStyle;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTitleDesc;
import com.kakao.talk.bubble.plusleverage.model.component.PlusVideo;
import com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.plusfriend.video.PlusFriendVideoFullViewActivity;
import com.kakao.talk.plusfriend.video.view.FullViewButtonInfo;
import com.kakao.talk.plusfriend.video.view.PlusFriendPlayerNetworkAlertView;
import com.kakao.talk.plusfriend.view.RoundedConstraintAspectRatioLayout;
import com.kakao.talk.widget.EllipsizeTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.tv.player.network.exception.NetworkException;
import com.kakao.tv.player.view.KakaoTVPlayerView;
import com.kakao.tv.player.widget.KakaoTVProgressBar;
import eA.D;
import eA.I;
import in.y;
import iy0.s;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.EnumC1925a;
import ry0.InterfaceC2891b;

/* JADX INFO: compiled from: PlusFeedViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ~2\u00020\u00012\u00020\u0002:\u0003\u007f\u0080\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ!\u0010\"\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b*\u0010+J)\u00100\u001a\u00020\t2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b2\u0010\u000fJ\u0017\u00105\u001a\u0002032\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\t2\u0006\u0010-\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J'\u0010@\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=H\u0002¢\u0006\u0004\b@\u0010AJ+\u0010H\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020:H\u0002¢\u0006\u0004\bN\u0010<J\u0011\u0010O\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\bQ\u0010\u000fJ\u0017\u0010R\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\bR\u0010\u000fJ\u0017\u0010S\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\bS\u0010\u000fJ\u0017\u0010T\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\bT\u0010\u000fR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R \u0010`\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020:0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR6\u0010p\u001a\u0016\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\t\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR0\u0010x\u001a\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010qj\u0004\u0018\u0001`r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010}\u001a\u00020:8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010f\u001a\u0004\bz\u0010<\"\u0004\b{\u0010|¨\u0006\u0081\u0001"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/k;", "Lcom/kakao/talk/bubble/plusleverage/view/content/e;", "Lkn/b;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "", "Y1", "()V", "Landroid/view/ViewGroup;", "layout", "I1", "(Landroid/view/ViewGroup;)V", "q2", "F1", "J1", "H1", "K1", "p2", "T1", "s2", "G1", "n2", "root", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "header", "o2", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;)V", "f2", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "profile", "j2", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "m2", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "social", "l2", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;)V", "Landroid/view/View;", "view", "", "socialType", "k2", "(Landroid/view/View;ILcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;)V", "g2", "", "title", "V1", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/widget/TableLayout;", "d2", "(Landroid/widget/TableLayout;)V", "", "Z1", "()Z", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListItems", "b2", "(Landroid/view/ViewGroup;Ljava/util/List;)V", "Landroid/widget/TextView;", "textView", "", "text", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "c2", "(Landroid/widget/TextView;Ljava/lang/CharSequence;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "Lcom/kakao/talk/bubble/plusleverage/view/content/k$b;", "type", "e2", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/view/content/k$b;)V", "a2", "G", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "y", "z", "p1", "r2", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "B", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "U1", "()Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "setContent", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;)V", "content", "Ljava/util/EnumMap;", "C", "Ljava/util/EnumMap;", "itemValidMap", "Lin/y;", "D", "Lin/y;", "thumbnailListLayout", "E", "Z", "feedInfoVisible", "Lkotlin/Function2;", "Lcom/kakao/tv/player/view/KakaoTVPlayerView;", "F", "Lkotlin/jvm/functions/Function2;", "X1", "()Lkotlin/jvm/functions/Function2;", "i2", "(Lkotlin/jvm/functions/Function2;)V", "onPlayerStateChanged", "Lkotlin/Function0;", "Lcom/kakao/talk/plusfriend/extension/PlusAction;", "Lkotlin/jvm/functions/Function0;", "W1", "()Lkotlin/jvm/functions/Function0;", "h2", "(Lkotlin/jvm/functions/Function0;)V", "onErrorIntercepted", "H", "d", "c", "(Z)V", "isBuild", "I", "b", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class k extends com.kakao.talk.bubble.plusleverage.view.content.e implements InterfaceC2891b {
    public static final int J = 8;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public PlusFeedContent content;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final EnumMap<b, Boolean> itemValidMap;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public y thumbnailListLayout;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public boolean feedInfoVisible;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Function2<? super KakaoTVPlayerView, ? super Integer, Unit> onPlayerStateChanged;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public Function0<Unit> onErrorIntercepted;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isBuild;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PlusFeedViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/k$b;", "", "<init>", "(Ljava/lang/String;I)V", "HD", "PR", "THT", "IMT", "ITL", "ILS", "TI", "BU", "SO", "V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b HD = new b("HD", 0);
        public static final b PR = new b("PR", 1);
        public static final b THT = new b("THT", 2);
        public static final b IMT = new b("IMT", 3);
        public static final b ITL = new b("ITL", 4);
        public static final b ILS = new b("ILS", 5);
        public static final b TI = new b("TI", 6);
        public static final b BU = new b("BU", 7);
        public static final b SO = new b("SO", 8);
        public static final b V = new b("V", 9);

        private static final /* synthetic */ b[] $values() {
            return new b[]{HD, PR, THT, IMT, ITL, ILS, TI, BU, SO, V};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: PlusFeedViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.HD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.PR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.IMT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.THT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.ITL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: PlusFeedViewItem.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/k$d", "Lm60/b;", "Lcom/kakao/tv/player/network/exception/NetworkException;", "exception", "", "a", "(Lcom/kakao/tv/player/network/exception/NetworkException;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements m60.b {
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;
        public final /* synthetic */ ImageView d;
        public final /* synthetic */ TextView e;
        public final /* synthetic */ ImageView f;
        public final /* synthetic */ ImageView g;
        public final /* synthetic */ ConstraintLayout h;

        public d(View view, View view2, ImageView imageView, TextView textView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout) {
            this.b = view;
            this.c = view2;
            this.d = imageView;
            this.e = textView;
            this.f = imageView2;
            this.g = imageView3;
            this.h = constraintLayout;
        }

        public boolean a(NetworkException exception) {
            Intrinsics.j(exception, "exception");
            Function0<Unit> function0W1 = k.this.W1();
            if (function0W1 != null) {
                function0W1.invoke();
            }
            this.b.setClickable(false);
            this.b.setLongClickable(false);
            View view = this.c;
            if (view != null) {
                s50.h.e(view);
            }
            ImageView imageView = this.d;
            if (imageView != null) {
                s50.h.e(imageView);
            }
            TextView textView = this.e;
            if (textView != null) {
                s50.h.e(textView);
            }
            ImageView imageView2 = this.f;
            if (imageView2 != null) {
                s50.h.e(imageView2);
            }
            ImageView imageView3 = this.g;
            if (imageView3 != null) {
                EU.b.b(imageView3, 0L, 1, (Object) null);
            }
            ConstraintLayout constraintLayout = this.h;
            if (constraintLayout != null) {
                s50.h.e(constraintLayout);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: PlusFeedViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/k$f", "Lin/y$b;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f implements y.b {
        public f() {
        }

        @Override // in.y.b
        public float a(PlusThumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (k.this.f0()) {
                if (k.this.getContent().i()) {
                    return 1.0f;
                }
                return Math.min(Math.max(width, 0.5f), 2.0f);
            }
            if (k.this.getContent().i()) {
                return 1.0f;
            }
            return ((k) viewItem).c0() ? Math.min(Math.max(width, 0.5f), 2.0f) : (thumbnail == null || !thumbnail.h()) ? Math.min(Math.max(width, 0.5f), 2.0f) : k.this.getContext().getResources().getDimensionPixelSize(2131165350) / ((int) (38 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        PlusContent content = plusLeverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent");
        this.content = (PlusFeedContent) content;
        this.itemValidMap = new EnumMap<>(b.class);
        this.thumbnailListLayout = new y(this.content.getThumbnailCnt(), this.content.B());
        PlusSocial social = this.content.getSocial();
        if (social != null) {
            social.e(3);
        }
    }

    public static final Unit L1(TextView textView, View view, ImageView imageView, ImageView imageView2, PlusFriendPlayerNetworkAlertView plusFriendPlayerNetworkAlertView) {
        if (textView != null) {
            s50.h.e(textView);
        }
        if (view != null) {
            s50.h.e(view);
        }
        if (imageView != null) {
            s50.h.e(imageView);
        }
        if (imageView2 != null) {
            s50.h.e(imageView2);
        }
        if (plusFriendPlayerNetworkAlertView != null) {
            s50.h.e(plusFriendPlayerNetworkAlertView);
        }
        return Unit.a;
    }

    public static final Unit M1(View view, k kVar) {
        FragmentActivity context = view.getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? context : null;
        if (fragmentActivity != null) {
            cL.e.o(fragmentActivity, kVar.J(), kVar.getChatLog(), false, false, (e0) null, 48, (Object) null);
        }
        return Unit.a;
    }

    public static final Unit N1(KakaoTVPlayerView kakaoTVPlayerView, final View view, k kVar, String str, String str2, View view2) {
        Pair pair;
        String la;
        String strA;
        Intrinsics.j(view2, "it");
        Intrinsics.g(kakaoTVPlayerView);
        if (FU.j.d(kakaoTVPlayerView)) {
            return Unit.a;
        }
        L00.p pVar = L00.p.a;
        Context context = view.getContext();
        Intrinsics.i(context, "getContext(...)");
        if (pVar.c(context)) {
            b.Companion companion = com.kakao.talk.core.ui.widget.dialog.b.INSTANCE;
            Context context2 = view.getContext();
            Intrinsics.i(context2, "getContext(...)");
            b.a.U(b.Companion.d(companion, context2, null, 2, null).E(2132021286), 2132017165, null, 2, null).o(false).k0();
            return Unit.a;
        }
        C.g gVar = C.g.a;
        com.kakao.talk.db.model.chatlog.c chatLog = kVar.getChatLog();
        Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
        gVar.i(((com.kakao.talk.db.model.chatlog.q) chatLog).getUserId(), kakaoTVPlayerView.n2(), kVar.getLeverageInfo().getServiceId(), kVar.getLeverageInfo().getDocId(), kVar.getLeverageInfo().p());
        kVar.E0(null, C1582d.a.Video.getValue());
        com.kakao.talk.db.model.chatlog.c chatLog2 = kVar.getChatLog();
        Friend friendP = IZ.C.a.p(chatLog2 != null ? chatLog2.getUserId() : 0L);
        PlusHeader header = kVar.content.getHeader();
        String strD = header != null ? header.d() : null;
        PlusTextItem textItem = kVar.content.getTextItem();
        String strD2 = textItem != null ? textItem.d() : null;
        PlusTextItem textItem2 = kVar.content.getTextItem();
        if (textItem2 != null && (strA = textItem2.a()) != null) {
            strD2 = (strD2 == null || StringsKt__StringsKt.z0(strD2)) ? strA : ((Object) strD2) + "\n" + strA;
        }
        String str3 = strD2;
        List<PlusButtonListItem> listO = kVar.content.o();
        if (listO != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listO) {
                PlusButton button = ((PlusButtonListItem) obj).getButton();
                Boolean boolValueOf = button != null ? Boolean.valueOf(button.m()) : null;
                Object arrayList = linkedHashMap.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            List list = (List) linkedHashMap.get(Boolean.TRUE);
            List list2 = (List) linkedHashMap.get(Boolean.FALSE);
            pair = new Pair(list != null ? (PlusButtonListItem) CollectionsKt.firstOrNull(list) : null, list2 != null ? (PlusButtonListItem) CollectionsKt.firstOrNull(list2) : null);
        } else {
            pair = new Pair((Object) null, (Object) null);
        }
        PlusButtonListItem plusButtonListItem = (PlusButtonListItem) pair.c();
        PlusButtonListItem plusButtonListItem2 = (PlusButtonListItem) pair.d();
        PlusLink link = kVar.getLeverageInfo().getLink();
        if (link == null || (la = link.getLca()) == null) {
            PlusLink link2 = kVar.getLeverageInfo().getLink();
            la = link2 != null ? link2.getLa() : null;
            if (la == null) {
                PlusLink link3 = kVar.getLeverageInfo().getLink();
                la = link3 != null ? link3.getLmo() : null;
            }
        }
        String serviceId = kVar.getLeverageInfo().getServiceId();
        String docId = kVar.getLeverageInfo().getDocId();
        String strP = kVar.getLeverageInfo().p();
        com.kakao.talk.db.model.chatlog.c chatLog3 = kVar.getChatLog();
        long id = chatLog3 != null ? chatLog3.getId() : -1L;
        PlusFriendVideoFullViewActivity.a aVar = PlusFriendVideoFullViewActivity.x1;
        Context context3 = view.getContext();
        Intrinsics.i(context3, "getContext(...)");
        long id2 = kVar.J().getId();
        Context context4 = view.getContext();
        Intrinsics.i(context4, "getContext(...)");
        FullViewButtonInfo fullViewButtonInfoA = en.a.a(plusButtonListItem2, context4, la);
        Context context5 = view.getContext();
        Intrinsics.i(context5, "getContext(...)");
        FullViewButtonInfo fullViewButtonInfoA2 = en.a.a(plusButtonListItem, context5, la);
        String string = view.getContext().getString(2132024382);
        Intrinsics.i(string, "getString(...)");
        final Intent intentA = aVar.a(context3, id2, friendP, str, str2, id, strD, str3, fullViewButtonInfoA, fullViewButtonInfoA2, new FullViewButtonInfo("", string, false, (String) null), serviceId, docId, strP, EnumC1925a.C038.getPageId());
        HU.f fVar = HU.f.a;
        if (!fVar.p3()) {
            kVar.T1();
            if (!fVar.g3() || !kakaoTVPlayerView.n2()) {
                K.a.a();
            } else if (s.J(kVar.getLeverageInfo().getCarouselType(), "carousel_feed", true)) {
                K.a.f(kakaoTVPlayerView, new a.a(id, kVar.getCardPosition()));
            } else {
                K.a.f(kakaoTVPlayerView, new a.b(id));
            }
            view.getContext().startActivity(intentA);
            return Unit.a;
        }
        b.Companion companion2 = com.kakao.talk.core.ui.widget.dialog.b.INSTANCE;
        Context context6 = view.getContext();
        Intrinsics.i(context6, "getContext(...)");
        b.a aVarD = b.Companion.d(companion2, context6, null, 2, null);
        aVarD.e0(2132024976);
        aVarD.E(2132021239);
        aVarD.v(false);
        aVarD.S(2132017157, new Function2() { // from class: jn.n
            public final Object invoke(Object obj2, Object obj3) {
                return com.kakao.talk.bubble.plusleverage.view.content.k.O1((Dialog) obj2, obj3);
            }
        });
        aVarD.G(2132017156, new Function2() { // from class: jn.o
            public final Object invoke(Object obj2, Object obj3) {
                return com.kakao.talk.bubble.plusleverage.view.content.k.P1((Dialog) obj2, obj3);
            }
        });
        aVarD.O(new DialogInterface.OnDismissListener() { // from class: jn.p
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                com.kakao.talk.bubble.plusleverage.view.content.k.Q1(view, intentA, dialogInterface);
            }
        });
        aVarD.k0();
        return Unit.a;
    }

    public static final Unit O1(Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "dialog");
        HU.f.a.f6(RL.m.Always.getValue());
        Tp.a.a.b(new I(2));
        dialog.dismiss();
        return Unit.a;
    }

    public static final Unit P1(Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "dialog");
        dialog.dismiss();
        return Unit.a;
    }

    public static final void Q1(View view, Intent intent, DialogInterface dialogInterface) {
        view.getContext().startActivity(intent);
        HU.f.a.f4(false);
    }

    public static final void R1(View view, KakaoTVPlayerView kakaoTVPlayerView, k kVar, ImageView imageView, View view2) {
        L00.p pVar = L00.p.a;
        Context context = view.getContext();
        Intrinsics.i(context, "getContext(...)");
        boolean zC = pVar.c(context);
        boolean z = false;
        if (zC && kakaoTVPlayerView != null && kakaoTVPlayerView.h2()) {
            b.Companion companion = com.kakao.talk.core.ui.widget.dialog.b.INSTANCE;
            Context context2 = view.getContext();
            Intrinsics.i(context2, "getContext(...)");
            b.a.U(b.Companion.d(companion, context2, null, 2, null).E(2132021286), 2132017165, null, 2, null).o(false).k0();
            return;
        }
        C.g gVar = C.g.a;
        com.kakao.talk.db.model.chatlog.c chatLog = kVar.getChatLog();
        Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
        gVar.h(((com.kakao.talk.db.model.chatlog.q) chatLog).getUserId(), kakaoTVPlayerView != null && kakaoTVPlayerView.h2(), kVar.getLeverageInfo().getServiceId(), kVar.getLeverageInfo().getDocId(), kVar.getLeverageInfo().p());
        if (kakaoTVPlayerView != null && kakaoTVPlayerView.h2()) {
            z = true;
        }
        boolean z2 = !z;
        imageView.setSelected(z2);
        imageView.setContentDescription(!z ? view.getContext().getString(2132024381) : view.getContext().getString(2132024380));
        P40.a.a.g(imageView);
        Tp.a.a.b(new D(44, Boolean.valueOf(z2)));
        kakaoTVPlayerView.f4(z2, true);
    }

    public static final void S1(ConstraintLayout constraintLayout, String str, ImageView imageView, Bitmap bitmap, yK.f fVar) {
        Intrinsics.j(fVar, "<unused var>");
        x60.e.c(constraintLayout, 0L, (x60.a) null, 3, (Object) null);
    }

    public final void F1(ViewGroup layout) {
        View viewInflate;
        if (!getLeverageInfo().D() || (viewInflate = getInflater().inflate(2131560212, layout, false)) == null) {
            return;
        }
        layout.addView(viewInflate);
        View viewFindViewById = layout.findViewById(2131363090);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        s50.h.o(viewFindViewById);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public PlusLink G() {
        return this.content.getLink();
    }

    public final void G1(ViewGroup layout) {
        View viewFindViewById = layout.findViewById(2131362533);
        ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        if (viewGroup == null) {
            return;
        }
        w(viewGroup, this.content.o(), this.content.p());
    }

    public final void H1(ViewGroup layout) {
        if (this.content.getVideo() == null) {
            this.thumbnailListLayout.a(getInflater(), layout);
        }
    }

    public final void I1(ViewGroup layout) {
        layout.setImportantForAccessibility(2);
        if (c0()) {
            layout.addView(getInflater().inflate(2131558925, layout, false));
        } else {
            layout.addView(getInflater().inflate(2131558924, layout, false));
        }
    }

    public final void J1(ViewGroup layout) {
        View viewInflate;
        if (!a2() || (viewInflate = getInflater().inflate(2131559972, layout, false)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(2131165317);
        layoutParams2.setMarginStart(dimensionPixelSize);
        layoutParams2.setMarginEnd(dimensionPixelSize);
        viewInflate.setLayoutParams(layoutParams2);
        layout.addView(viewInflate);
    }

    public final void K1(ViewGroup layout) {
        final String strF;
        final String strE;
        final View view;
        final ImageView imageView;
        PlusVideo video = this.content.getVideo();
        if (video == null || !video.isValid() || (strF = video.f()) == null || (strE = video.e()) == null) {
            return;
        }
        int iC = video.c();
        boolean zE = Intrinsics.e(video.getLive(), Boolean.TRUE);
        final View viewInflate = getInflater().inflate(2131559973, layout, false);
        if (viewInflate != null) {
            final KakaoTVPlayerView kakaoTVPlayerViewFindViewById = viewInflate.findViewById(2131364603);
            kakaoTVPlayerViewFindViewById.setImportantForAccessibility(2);
            final TextView textView = (TextView) viewInflate.findViewById(2131367430);
            final View viewFindViewById = viewInflate.findViewById(2131364541);
            final ImageView imageView2 = (ImageView) viewInflate.findViewById(2131362455);
            ImageView imageView3 = (ImageView) viewInflate.findViewById(2131362446);
            imageView3.setContentDescription(viewInflate.getContext().getString(2132024381));
            P40.a aVar = P40.a.a;
            Intrinsics.g(imageView3);
            P40.a.p(aVar, imageView3, (String) null, 2, (Object) null);
            final ConstraintLayout constraintLayoutFindViewById = viewInflate.findViewById(2131364576);
            constraintLayoutFindViewById.setImportantForAccessibility(2);
            ImageView imageView4 = (ImageView) viewInflate.findViewById(2131364575);
            View viewFindViewById2 = viewInflate.findViewById(2131363469);
            viewFindViewById2.setImportantForAccessibility(2);
            final PlusFriendPlayerNetworkAlertView plusFriendPlayerNetworkAlertViewFindViewById = viewInflate.findViewById(2131365835);
            plusFriendPlayerNetworkAlertViewFindViewById.setImportantForAccessibility(2);
            KakaoTVProgressBar kakaoTVProgressBarFindViewById = viewInflate.findViewById(2131364752);
            TextView textView2 = (TextView) kakaoTVPlayerViewFindViewById.findViewById(2131367030);
            if (textView2 != null) {
                imageView = imageView3;
                textView2.setTextColor(D2.b.getColor(viewInflate.getContext(), 2131100239));
            } else {
                imageView = imageView3;
            }
            com.kakao.talk.activity.d context = viewInflate.getContext();
            com.kakao.talk.activity.d dVar = context instanceof com.kakao.talk.activity.d ? context : null;
            if (dVar != null) {
                kakaoTVPlayerViewFindViewById.setParentLifecycle(dVar);
            }
            kakaoTVPlayerViewFindViewById.Q0(new I.a());
            kakaoTVPlayerViewFindViewById.Q0(new J.a());
            kakaoTVPlayerViewFindViewById.Q0(new H.a());
            kakaoTVPlayerViewFindViewById.Q0(new b.a(strE, new Function0() { // from class: jn.i
                public final Object invoke() {
                    return com.kakao.talk.bubble.plusleverage.view.content.k.L1(textView, viewFindViewById, imageView2, imageView, plusFriendPlayerNetworkAlertViewFindViewById);
                }
            }, new Function0() { // from class: jn.j
                public final Object invoke() {
                    return com.kakao.talk.bubble.plusleverage.view.content.k.M1(viewInflate, this);
                }
            }));
            kakaoTVPlayerViewFindViewById.setErrorInterceptor(new d(viewFindViewById2, viewFindViewById, imageView, textView, imageView2, imageView4, constraintLayoutFindViewById));
            final ImageView imageView5 = imageView;
            kakaoTVPlayerViewFindViewById.setPlayerListener(new e(kakaoTVPlayerViewFindViewById, kakaoTVProgressBarFindViewById, viewFindViewById2, video, imageView2, imageView5, constraintLayoutFindViewById, imageView4, viewFindViewById, textView, viewInflate, zE));
            if (video.j()) {
                imageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
            if (zE) {
                Intrinsics.g(viewFindViewById);
                s50.h.o(viewFindViewById);
                Intrinsics.g(textView);
                s50.h.e(textView);
            } else {
                Intrinsics.g(viewFindViewById);
                s50.h.e(viewFindViewById);
                Intrinsics.g(textView);
                s50.h.o(textView);
                textView.setText(Y0.a.i(iC));
            }
            Intrinsics.g(imageView2);
            s50.h.o(imageView2);
            if (imageView5 != null) {
                s50.h.e(imageView5);
            }
            Intrinsics.g(plusFriendPlayerNetworkAlertViewFindViewById);
            s50.h.p(plusFriendPlayerNetworkAlertViewFindViewById, !HU.f.a.g3());
            Function1 function1 = new Function1() { // from class: jn.k
                public final Object invoke(Object obj) {
                    return com.kakao.talk.bubble.plusleverage.view.content.k.N1(kakaoTVPlayerViewFindViewById, viewInflate, this, strF, strE, (View) obj);
                }
            };
            view = viewInflate;
            s50.h.m(viewFindViewById2, 0L, function1, 1, (Object) null);
            viewFindViewById2.setOnLongClickListener(getOnLongClickListener());
            if (imageView5 != null) {
                imageView5.setSelected(true);
            }
            Intrinsics.g(imageView5);
            aVar.g(imageView5);
            imageView5.setOnClickListener(new View.OnClickListener() { // from class: jn.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.kakao.talk.bubble.plusleverage.view.content.k.R1(view, kakaoTVPlayerViewFindViewById, this, imageView5, view2);
                }
            });
            EU.s.f(EU.s.a, strE, imageView4, new yK.d() { // from class: jn.m
                public final void onLoadingComplete(String str, ImageView imageView6, Bitmap bitmap, yK.f fVar) {
                    com.kakao.talk.bubble.plusleverage.view.content.k.S1(constraintLayoutFindViewById, str, imageView6, bitmap, fVar);
                }
            }, 0, (Function1) null, (Integer) null, 56, (Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(view.getContext().getString(2132021169));
            sb.append(", ");
            if (!zE) {
                sb.append(view.getContext().getString(2132017328, Integer.valueOf(iC / 60), Integer.valueOf(iC % 60)));
                sb.append(", ");
            }
            sb.append(view.getContext().getString(2132018998));
            view.setContentDescription(sb.toString());
            Objects.toString(view.getContentDescription());
            P40.a.p(aVar, view, (String) null, 2, (Object) null);
        } else {
            view = null;
        }
        layout.addView(view);
    }

    public final void T1() {
        mf.h hVarM3;
        ChatRoomHolderActivity chatRoomHolderActivityG = com.kakao.talk.activity.b.d.a().g();
        if (chatRoomHolderActivityG instanceof ChatRoomHolderActivity) {
            com.kakao.talk.activity.chatroom.d dVarN1 = chatRoomHolderActivityG.N1();
            if (dVarN1 == null || (hVarM3 = dVarN1.M3()) == null) {
                return;
            }
            hVarM3.a();
            return;
        }
        if (chatRoomHolderActivityG instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) chatRoomHolderActivityG;
            if (mainActivity.e3() != null) {
                mainActivity.B3().M3().a();
            }
        }
    }

    /* JADX INFO: renamed from: U1, reason: from getter */
    public final PlusFeedContent getContent() {
        return this.content;
    }

    public final String V1(String title) {
        if (!t.u(title) || title.length() <= 6) {
            return title;
        }
        return ((Object) title.subSequence(0, 6)) + "…";
    }

    public final Function0<Unit> W1() {
        return this.onErrorIntercepted;
    }

    public final Function2<KakaoTVPlayerView, Integer, Unit> X1() {
        return this.onPlayerStateChanged;
    }

    public final void Y1() {
        this.itemValidMap.clear();
        EnumMap<b, Boolean> enumMap = this.itemValidMap;
        b bVar = b.HD;
        Boolean bool = Boolean.FALSE;
        enumMap.put(bVar, bool);
        this.itemValidMap.put(b.PR, bool);
        this.itemValidMap.put(b.IMT, bool);
        this.itemValidMap.put(b.THT, bool);
        this.itemValidMap.put(b.ITL, bool);
        this.itemValidMap.put(b.ILS, bool);
        this.itemValidMap.put(b.TI, bool);
        this.itemValidMap.put(b.SO, bool);
        this.itemValidMap.put(b.BU, bool);
        this.itemValidMap.put(b.V, bool);
    }

    public final boolean Z1() {
        List<PlusItemList> listS = this.content.s();
        return listS != null && (listS.isEmpty() ^ true);
    }

    @Override // ry0.InterfaceC2890a
    public CoroutineContext a() {
        return InterfaceC2891b.a.b(this);
    }

    public final boolean a2() {
        PlusHeader header = this.content.getHeader();
        if (header == null || !header.e()) {
            PlusHeader header2 = this.content.getHeader();
            if (header2 == null || !header2.isValid()) {
                return false;
            }
            List<PlusThumbnailListItem> listB = this.content.B();
            if (listB != null && !listB.isEmpty()) {
                return false;
            }
            PlusVideo video = this.content.getVideo();
            String strE = video != null ? video.e() : null;
            if (strE != null && strE.length() != 0) {
                return false;
            }
            PlusVideo video2 = this.content.getVideo();
            String strF = video2 != null ? video2.f() : null;
            if (strF != null && strF.length() != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // ry0.InterfaceC2891b
    public void b(Function0<Unit> function0) {
        InterfaceC2891b.a.a(this, function0);
    }

    public final void b2(ViewGroup layout, List<PlusButtonListItem> buttonListItems) {
        View viewFindViewById = layout.findViewById(2131362321);
        if (viewFindViewById == null) {
            return;
        }
        View viewFindViewById2 = layout.findViewById(2131362533);
        Intrinsics.h(viewFindViewById2, "null cannot be cast to non-null type android.view.ViewGroup");
        boolean zL1 = l1((ViewGroup) viewFindViewById2, buttonListItems, this.content.p());
        this.itemValidMap.put(b.BU, Boolean.valueOf(zL1));
        if (!this.feedInfoVisible && zL1) {
            this.feedInfoVisible = true;
        }
        Boolean bool = this.itemValidMap.get(b.SO);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2) || Intrinsics.e(this.itemValidMap.get(b.TI), bool2) || Intrinsics.e(this.itemValidMap.get(b.ITL), bool2) || Intrinsics.e(this.itemValidMap.get(b.IMT), bool2) || ((Intrinsics.e(this.itemValidMap.get(b.HD), bool2) && !a2()) || Intrinsics.e(this.itemValidMap.get(b.PR), bool2))) {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        } else {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), (int) (11 * Resources.getSystem().getDisplayMetrics().density), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
    }

    @Override // ry0.InterfaceC2891b
    public void c(boolean z) {
        this.isBuild = z;
    }

    public final void c2(TextView textView, CharSequence text, PlusLink link) {
        com.kakao.talk.util.h.g(com.kakao.talk.util.h.a, textView, text, true, 1.0f, J(), getChatLog(), (TextAttribute) null, false, 192, (Object) null);
        if (text == null || text.length() == 0 || link == null || !link.isValid()) {
            return;
        }
        textView.setContentDescription(textView.getText());
        P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
    }

    @Override // ry0.InterfaceC2891b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsBuild() {
        return this.isBuild;
    }

    public final void d2(TableLayout view) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setSize((int) (5 * Resources.getSystem().getDisplayMetrics().density), (int) (2 * Resources.getSystem().getDisplayMetrics().density));
        view.setDividerDrawable(gradientDrawable);
    }

    public final void e2(ViewGroup layout, b type) {
        View viewFindViewById;
        View viewFindViewById2;
        int[] iArr = c.a;
        int i = iArr[type.ordinal()];
        if (i == 1 || i == 2) {
            Boolean bool = this.itemValidMap.get(b.IMT);
            Boolean bool2 = Boolean.TRUE;
            i = (Intrinsics.e(bool, bool2) || Intrinsics.e(this.itemValidMap.get(b.THT), bool2) || Intrinsics.e(this.itemValidMap.get(b.ITL), bool2) || Intrinsics.e(this.itemValidMap.get(b.TI), bool2) || Intrinsics.e(this.itemValidMap.get(b.SO), bool2)) ? 2131235695 : 0;
            int i2 = iArr[type.ordinal()];
            if (i2 != 1) {
                if (i2 == 2 && (viewFindViewById = layout.findViewById(2131364978)) != null) {
                    viewFindViewById.setBackgroundResource(i);
                    return;
                }
                return;
            }
            if (a2()) {
                View viewFindViewById3 = layout.findViewById(2131364995);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setBackgroundResource(i);
                    return;
                }
                return;
            }
            View viewFindViewById4 = layout.findViewById(2131364967);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setBackgroundResource(i);
                return;
            }
            return;
        }
        if (i != 3 && i != 4) {
            if (i != 5) {
                return;
            }
            Boolean bool3 = this.itemValidMap.get(b.ILS);
            Boolean bool4 = Boolean.TRUE;
            if (Intrinsics.e(bool3, bool4) && (Intrinsics.e(this.itemValidMap.get(b.TI), bool4) || Intrinsics.e(this.itemValidMap.get(b.SO), bool4))) {
                i = 2131235695;
            }
            View viewFindViewById5 = layout.findViewById(2131364975);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setBackgroundResource(i);
                return;
            }
            return;
        }
        Boolean bool5 = this.itemValidMap.get(b.ITL);
        Boolean bool6 = Boolean.TRUE;
        i = (Intrinsics.e(bool5, bool6) || Intrinsics.e(this.itemValidMap.get(b.TI), bool6) || Intrinsics.e(this.itemValidMap.get(b.SO), bool6)) ? 2131235695 : 0;
        int i3 = iArr[type.ordinal()];
        if (i3 != 3) {
            if (i3 == 4 && (viewFindViewById2 = layout.findViewById(2131364986)) != null) {
                viewFindViewById2.setBackgroundResource(i);
                return;
            }
            return;
        }
        View viewFindViewById6 = layout.findViewById(2131364972);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setBackgroundResource(i);
        }
    }

    public final void f2(ViewGroup root, PlusHeader header) {
        k kVar;
        ViewGroup viewGroup = (ViewGroup) root.findViewById(2131364967);
        TextView textView = (TextView) root.findViewById(2131364971);
        ImageView imageView = (ImageView) root.findViewById(2131364970);
        this.itemValidMap.put(b.HD, Boolean.valueOf(header != null && header.isValid()));
        if (header != null) {
            String icon = header.getIcon();
            if (icon != null && !StringsKt__StringsKt.z0(icon)) {
                if (imageView != null) {
                    s50.h.o(imageView);
                }
                yK.e.u(O(), header.getIcon(), imageView, (yK.d) null, 4, (Object) null);
            } else if (imageView != null) {
                s50.h.e(imageView);
            }
            ViewGroup viewGroup2 = null;
            if (textView != null) {
                textView.setText(header.d());
                PlusLink link = header.getLink();
                if (link != null && link.isValid()) {
                    textView.setContentDescription(textView.getText());
                    P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
                }
                E(textView);
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(header.isValid() ? 0 : 8);
                Y0(viewGroup, C1582d.a.Header.getValue());
                kVar = this;
                n.W0(kVar, viewGroup, header.getLink(), false, 4, null);
                viewGroup2 = viewGroup;
            } else {
                kVar = this;
            }
            if (viewGroup2 == null) {
            }
            if (kVar.feedInfoVisible && header != null && header.isValid()) {
                kVar.feedInfoVisible = true;
                return;
            }
            return;
        }
        kVar = this;
        if (viewGroup != null) {
            s50.h.e(viewGroup);
            Unit unit = Unit.a;
        }
        if (kVar.feedInfoVisible) {
        }
    }

    @SuppressLint({"CheckResult"})
    public final void g2(ViewGroup layout) {
        String strA;
        String strB;
        PlusItemListSummary itemListSummary;
        int size;
        TableLayout tableLayout = (TableLayout) layout.findViewById(2131364975);
        if (tableLayout == null) {
            return;
        }
        tableLayout.removeAllViews();
        if (!Z1()) {
            s50.h.e(tableLayout);
            return;
        }
        s50.h.o(tableLayout);
        ArrayList arrayList = new ArrayList();
        int i = f0() ? 5 : 10;
        List<PlusItemList> listS = this.content.s();
        if (listS != null) {
            List<PlusItemList> listS2 = this.content.s();
            Intrinsics.g(listS2);
            if (listS2.size() >= i) {
                size = i;
            } else {
                List<PlusItemList> listS3 = this.content.s();
                Intrinsics.g(listS3);
                size = listS3.size();
            }
            List<PlusItemList> listSubList = listS.subList(0, size);
            if (listSubList != null) {
                arrayList.addAll(listSubList);
            }
        }
        PlusItemListSummary itemListSummary2 = this.content.getItemListSummary();
        if (itemListSummary2 != null && itemListSummary2.isValid()) {
            arrayList.add(new PlusItemList(itemListSummary2.getTitleDesc()));
            this.itemValidMap.put(b.ILS, Boolean.TRUE);
        }
        this.feedInfoVisible = true;
        List<PlusItemList> listTake = CollectionsKt.take(arrayList, i + (Intrinsics.e(this.itemValidMap.get(b.ILS), Boolean.TRUE) ? 1 : 0));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        for (PlusItemList plusItemList : listTake) {
            View viewInflate = (Intrinsics.e(CollectionsKt.last(arrayList), plusItemList) && (itemListSummary = this.content.getItemListSummary()) != null && itemListSummary.isValid()) ? LayoutInflater.from(getContext()).inflate(2131559963, (ViewGroup) null, false) : LayoutInflater.from(getContext()).inflate(2131559966, (ViewGroup) null, false);
            int iN = PlusFeedContent.n(this.content, "ITL", 0, 2, null);
            TextView textView = (TextView) viewInflate.findViewById(2131364977);
            String str = "";
            if (textView != null) {
                PlusTitleDesc titleDesc = plusItemList.getTitleDesc();
                if (titleDesc == null || (strB = titleDesc.b()) == null) {
                    strB = "";
                }
                textView.setText(V1(strB));
                E(textView);
            }
            TextView textView2 = (TextView) viewInflate.findViewById(2131364976);
            if (textView2 != null) {
                PlusTitleDesc titleDesc2 = plusItemList.getTitleDesc();
                if (titleDesc2 != null && (strA = titleDesc2.a()) != null) {
                    str = strA;
                }
                textView2.setText(str);
                textView2.setGravity(iN);
                E(textView2);
            }
            arrayList2.add(viewInflate);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            tableLayout.addView((View) it.next());
        }
        d2(tableLayout);
        if (!this.feedInfoVisible) {
            this.feedInfoVisible = true;
        }
        this.itemValidMap.put(b.ITL, Boolean.TRUE);
        Y0(tableLayout, C1582d.a.ListItem.getValue());
        n.W0(this, tableLayout, null, false, 4, null);
    }

    public final void h2(Function0<Unit> function0) {
        this.onErrorIntercepted = function0;
    }

    public final void i2(Function2<? super KakaoTVPlayerView, ? super Integer, Unit> function2) {
        this.onPlayerStateChanged = function2;
    }

    public final void j2(ViewGroup layout, PlusProfile profile) {
        k kVar;
        TextView textView;
        View viewFindViewById = layout.findViewById(2131364978);
        if (Intrinsics.e(this.itemValidMap.get(b.HD), Boolean.TRUE)) {
            Intrinsics.g(viewFindViewById);
            s50.h.e(viewFindViewById);
            return;
        }
        if (profile == null || !profile.isValid()) {
            kVar = this;
            Intrinsics.g(viewFindViewById);
            s50.h.e(viewFindViewById);
        } else {
            ProfileView profileViewFindViewById = layout.findViewById(2131365996);
            if (profileViewFindViewById != null) {
                profileViewFindViewById.setDefaultProfileColor(2131101896);
                profileViewFindViewById.load(profile.b());
            }
            String strC = profile.c();
            if (strC != null && !StringsKt__StringsKt.z0(strC) && (textView = (TextView) layout.findViewById(2131364979)) != null) {
                textView.setText(profile.c());
                textView.setContentDescription(profile.c());
                P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
                E(textView);
            }
            Y0(viewFindViewById, C1582d.a.Profile.getValue());
            kVar = this;
            n.W0(kVar, viewFindViewById, profile.getLink(), false, 4, null);
        }
        EnumMap<b, Boolean> enumMap = kVar.itemValidMap;
        b bVar = b.PR;
        Intrinsics.g(viewFindViewById);
        enumMap.put(bVar, Boolean.valueOf(viewFindViewById.getVisibility() == 0));
        if (viewFindViewById.getVisibility() != 0 || kVar.feedInfoVisible) {
            return;
        }
        kVar.feedInfoVisible = true;
    }

    public final void k2(View view, int socialType, PlusSocial social) {
        TextView textView;
        ImageView imageView = (ImageView) view.findViewById(2131366631);
        if (imageView == null || (textView = (TextView) view.findViewById(2131366630)) == null || social == null) {
            return;
        }
        int iC = social.c(socialType);
        int iD = social.d(socialType);
        if (iC == 0 || iD == 0) {
            s50.h.e(view);
        } else {
            imageView.setBackgroundResource(iD);
            textView.setText(PlusSocial.INSTANCE.a(iC));
        }
    }

    public final void l2(ViewGroup layout, PlusSocial social) {
        k kVar;
        int i;
        View viewFindViewById = layout.findViewById(2131366626);
        if (social == null) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
                return;
            }
            return;
        }
        int[] iArr = {2131366627, 2131366628, 2131366629};
        int[] iArrE = social.e(3);
        int iC = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            View viewFindViewById2 = layout.findViewById(iArr[i2]);
            if (iArrE != null && (i = iArrE[i2]) != PlusSocial.i) {
                iC += social.c(i);
                Intrinsics.g(viewFindViewById2);
                k2(viewFindViewById2, iArrE[i2], social);
            } else if (viewFindViewById2 != null) {
                s50.h.e(viewFindViewById2);
            }
        }
        if (iC == 0) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
            }
            kVar = this;
        } else {
            Y0(viewFindViewById, C1582d.a.Social.getValue());
            kVar = this;
            n.W0(kVar, viewFindViewById, null, false, 4, null);
        }
        EnumMap<b, Boolean> enumMap = kVar.itemValidMap;
        b bVar = b.SO;
        Intrinsics.g(viewFindViewById);
        enumMap.put(bVar, Boolean.valueOf(viewFindViewById.getVisibility() == 0));
        if (viewFindViewById.getVisibility() == 0 && !kVar.feedInfoVisible) {
            kVar.feedInfoVisible = true;
        }
        Boolean bool = kVar.itemValidMap.get(b.TI);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2) || (Intrinsics.e(kVar.itemValidMap.get(b.ITL), bool2) && Intrinsics.e(kVar.itemValidMap.get(b.ILS), Boolean.FALSE))) {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        } else {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), (int) (11 * Resources.getSystem().getDisplayMetrics().density), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
    }

    public final void m2(ViewGroup layout, PlusTextItem textItem) {
        String strD;
        String strA;
        String strA2;
        String strA3;
        View viewFindViewById = layout.findViewById(2131364988);
        if (textItem == null || (((strD = textItem.d()) == null || StringsKt__StringsKt.z0(strD)) && ((strA = textItem.a()) == null || StringsKt__StringsKt.z0(strA)))) {
            if (viewFindViewById != null) {
                s50.h.e(viewFindViewById);
                return;
            }
            return;
        }
        if (Intrinsics.e(this.itemValidMap.get(b.ITL), Boolean.TRUE) && Intrinsics.e(this.itemValidMap.get(b.ILS), Boolean.FALSE)) {
            Intrinsics.g(viewFindViewById);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        } else {
            Intrinsics.g(viewFindViewById);
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), (int) (11 * Resources.getSystem().getDisplayMetrics().density), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
        Y0(viewFindViewById, C1582d.a.TextItem.getValue());
        n.W0(this, viewFindViewById, textItem.getLink(), false, 4, null);
        EllipsizeTextView ellipsizeTextView = (TextView) viewFindViewById.findViewById(2131364990);
        EllipsizeTextView ellipsizeTextView2 = (TextView) viewFindViewById.findViewById(2131364989);
        ellipsizeTextView2.setTextColor(D2.b.getColor(getContext(), 2131099880));
        if (o0()) {
            ellipsizeTextView2.setTextColor(D2.b.getColor(getContext(), 2131100602));
        }
        if (textItem.e()) {
            ellipsizeTextView.setMaxLines(500);
            if (ellipsizeTextView instanceof EllipsizeTextView) {
                ellipsizeTextView.setMaxLength(1500);
            }
            ellipsizeTextView2.setMaxLines(500);
            if (ellipsizeTextView2 instanceof EllipsizeTextView) {
                ellipsizeTextView2.setMaxLength(1500);
            }
        } else {
            ellipsizeTextView.setMaxLines(4);
            ellipsizeTextView2.setMaxLines(4);
            String strD2 = textItem.d();
            if (strD2 != null && !StringsKt__StringsKt.z0(strD2) && (strA3 = textItem.a()) != null && !StringsKt__StringsKt.z0(strA3)) {
                ellipsizeTextView.setMaxLines(2);
                ellipsizeTextView2.setMaxLines(2);
            }
        }
        Intrinsics.g(ellipsizeTextView);
        String strD3 = textItem.d();
        if (strD3 == null && (strD3 = textItem.a()) == null) {
            strD3 = "";
        }
        c2(ellipsizeTextView, strD3, textItem.getLink());
        Intrinsics.g(ellipsizeTextView2);
        String strA4 = textItem.a();
        c2(ellipsizeTextView2, strA4 != null ? strA4 : "", textItem.getLink());
        PlusStyle style = textItem.getStyle();
        if (style != null) {
            ellipsizeTextView.setGravity(PlusStyle.b(style, 0, 1, null));
            ellipsizeTextView2.setGravity(PlusStyle.b(style, 0, 1, null));
            String titleColor = style.getTitleColor();
            if (titleColor != null) {
                if (s.J("Red", titleColor, true)) {
                    ellipsizeTextView.setTextColor(D2.b.getColor(getContext(), 2131102282));
                } else if (s.J("Blue", titleColor, true)) {
                    ellipsizeTextView.setTextColor(D2.b.getColor(getContext(), 2131099827));
                }
            }
        }
        E(ellipsizeTextView);
        E(ellipsizeTextView2);
        String strD4 = textItem.d();
        if (strD4 == null || StringsKt__StringsKt.z0(strD4) || (strA2 = textItem.a()) == null || StringsKt__StringsKt.z0(strA2)) {
            s50.h.e(ellipsizeTextView2);
        }
        n.W0(this, ellipsizeTextView, textItem.getLink(), false, 4, null);
        n.W0(this, ellipsizeTextView2, textItem.getLink(), false, 4, null);
        this.itemValidMap.put(b.TI, Boolean.valueOf(viewFindViewById.getVisibility() == 0));
        if (viewFindViewById.getVisibility() != 0 || this.feedInfoVisible) {
            return;
        }
        this.feedInfoVisible = true;
    }

    public final void n2(ViewGroup layout) {
        k kVar;
        PlusImageTitle imageTitle;
        PlusImageTitle imageTitle2;
        String strA;
        PlusTitleDesc titleDesc;
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131364972);
        if (viewGroup == null) {
            return;
        }
        if (this.content.getImageTitle() == null || (imageTitle2 = this.content.getImageTitle()) == null || !imageTitle2.isValid()) {
            kVar = this;
            s50.h.e(viewGroup);
        } else {
            s50.h.o(viewGroup);
            TextView textView = (TextView) viewGroup.findViewById(2131364974);
            TextView textView2 = (TextView) viewGroup.findViewById(2131364973);
            ImageView imageView = (ImageView) viewGroup.findViewById(2131364313);
            PlusImageTitle imageTitle3 = this.content.getImageTitle();
            if (imageTitle3 != null && (titleDesc = imageTitle3.getTitleDesc()) != null) {
                if (textView != null) {
                    textView.setText(titleDesc.b());
                }
                if (textView2 != null) {
                    String strA2 = titleDesc.a();
                    textView2.setVisibility(!(strA2 == null || StringsKt__StringsKt.z0(strA2)) ? 0 : 8);
                }
                if (textView2 != null) {
                    textView2.setText(titleDesc.a());
                }
                E(textView);
                E(textView2);
            }
            PlusImageTitle imageTitle4 = this.content.getImageTitle();
            if (imageTitle4 == null || (strA = imageTitle4.a()) == null) {
                Intrinsics.g(imageView);
                s50.h.e(imageView);
            } else {
                Intrinsics.g(imageView);
                s50.h.o(imageView);
                yK.e.u(yK.e.e(yK.c.a.f().o(), 0, 1, (Object) null), strA, imageView, (yK.d) null, 4, (Object) null);
            }
            Y0(viewGroup, C1582d.a.ImageTitle.getValue());
            kVar = this;
            n.W0(kVar, viewGroup, null, false, 4, null);
            kVar.itemValidMap.put(b.IMT, Boolean.TRUE);
        }
        if (kVar.feedInfoVisible || (imageTitle = kVar.content.getImageTitle()) == null || !imageTitle.isValid()) {
            return;
        }
        kVar.feedInfoVisible = true;
    }

    public final void o2(ViewGroup root, PlusHeader header) {
        ViewGroup viewGroup = (ViewGroup) root.findViewById(2131364995);
        TextView textView = (TextView) root.findViewById(2131365001);
        ImageView imageView = (ImageView) root.findViewById(2131364996);
        this.itemValidMap.put(b.HD, Boolean.valueOf(header != null && header.isValid()));
        if (header != null) {
            String icon = header.getIcon();
            if (icon != null && !StringsKt__StringsKt.z0(icon)) {
                yK.e.u(O(), header.getIcon(), imageView, (yK.d) null, 4, (Object) null);
            } else if (imageView != null) {
                s50.h.e(imageView);
            }
            if (textView != null) {
                textView.setText(header.d());
                PlusLink link = header.getLink();
                if (link != null && link.h()) {
                    textView.setContentDescription(textView.getText());
                    P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
                }
                E(textView);
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(header.isValid() ? 0 : 8);
                Y0(viewGroup, C1582d.a.Header.getValue());
                n.W0(this, viewGroup, header.getLink(), false, 4, null);
            }
        }
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        q2(layout);
        if (this.content.getVideo() == null) {
            p2(layout);
        } else {
            s2(layout);
        }
        Iterator<Map.Entry<b, Boolean>> it = this.itemValidMap.entrySet().iterator();
        while (it.hasNext()) {
            b key = it.next().getKey();
            Intrinsics.i(key, "<get-key>(...)");
            e2(layout, key);
        }
        r2(layout);
        if (c0()) {
            View viewFindViewById = layout.findViewById(2131367731);
            Intrinsics.i(viewFindViewById, "findViewById(...)");
            viewFindViewById.setVisibility(this.feedInfoVisible ? 0 : 8);
        }
    }

    public final void p2(ViewGroup layout) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        this.thumbnailListLayout.k(new f());
        if (this.feedInfoVisible || getFooterType() != 2) {
            ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131367122);
            ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = 0;
            }
        } else {
            ViewGroup viewGroup2 = (ViewGroup) layout.findViewById(2131367122);
            ViewGroup.LayoutParams layoutParams2 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = (int) (11 * Resources.getSystem().getDisplayMetrics().density);
            }
            this.feedInfoVisible = true;
        }
        this.thumbnailListLayout.e(layout, this);
        this.thumbnailListLayout.f(layout, !this.feedInfoVisible, this, getLeverageInfo(), a2() || getLeverageInfo().D());
        this.itemValidMap.put(b.THT, Boolean.valueOf(this.content.getThumbnailCnt() > 0));
    }

    public final void q2(ViewGroup layout) {
        if (a2()) {
            o2(layout, this.content.getHeader());
            ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131364967);
            if (viewGroup != null) {
                s50.h.e(viewGroup);
            }
        } else {
            f2(layout, this.content.getHeader());
        }
        j2(layout, this.content.getProfile());
        n2(layout);
        g2(layout);
        m2(layout, this.content.getTextItem());
        l2(layout, this.content.getSocial());
        b2(layout, this.content.o());
    }

    public void r2(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (c0()) {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), 0);
        } else {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
        }
    }

    public final void s2(ViewGroup layout) {
        PlusVideo video;
        RoundedConstraintAspectRatioLayout roundedConstraintAspectRatioLayoutFindViewById = layout.findViewById(2131367700);
        if (roundedConstraintAspectRatioLayoutFindViewById == null || (video = this.content.getVideo()) == null || !video.isValid()) {
            return;
        }
        float dimension = getContext().getResources().getDimension(2131165337);
        PlusVideo video2 = this.content.getVideo();
        float fMin = 1.0f;
        float fD = video2 != null ? video2.d() : 1.0f;
        if (!video.h()) {
            fMin = (f0() || c0()) ? Math.min(Math.max(fD, 0.5f), 2.0f) : Math.min(Math.max(fD, 0.5f), 2.0f);
        }
        roundedConstraintAspectRatioLayoutFindViewById.setAspectRatio(fMin);
        if (this.feedInfoVisible) {
            roundedConstraintAspectRatioLayoutFindViewById.u(dimension, dimension, 0.0f, 0.0f);
        } else {
            roundedConstraintAspectRatioLayoutFindViewById.u(dimension, dimension, dimension, dimension);
        }
        this.itemValidMap.put(b.V, Boolean.valueOf(video.isValid()));
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        LinearLayout linearLayout;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.j(layout, "layout");
        super.y(layout);
        Y1();
        if (c0() && (linearLayout = (LinearLayout) layout.findViewById(2131362947)) != null && (layoutParams = linearLayout.getLayoutParams()) != null) {
            layoutParams.width = getContext().getResources().getConfiguration().orientation == 1 ? -1 : r50.i.a.i(getContext()) - ((int) (53 * Resources.getSystem().getDisplayMetrics().density));
        }
        F1(layout);
        J1(layout);
        H1(layout);
        K1(layout);
        I1(layout);
        G1(layout);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void z(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (c0()) {
            ((LinearLayout) layout.findViewById(2131365563)).getLayoutParams().width = getContext().getResources().getConfiguration().orientation == 1 ? -1 : r50.i.a.i(getContext()) - ((int) (53 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    /* JADX INFO: compiled from: PlusFeedViewItem.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/k$e", "Lm60/m;", "", "playerState", "", "onPlayerState", "(I)V", "", "currentPosition", "bufferedPosition", "duration", "onMediaTime", "(JJJ)V", "oneCycleRunningTimeMilliseconds", "onPlaybackRepeat", "(J)V", "", "url", "", "openLink", "(Ljava/lang/String;)Z", "purchaseLink", "onClickPurchase", "(Ljava/lang/String;)V", "onLongClickErrorView", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e extends m60.m {
        public final /* synthetic */ KakaoTVPlayerView b;
        public final /* synthetic */ KakaoTVProgressBar c;
        public final /* synthetic */ View d;
        public final /* synthetic */ PlusVideo e;
        public final /* synthetic */ ImageView f;
        public final /* synthetic */ ImageView g;
        public final /* synthetic */ ConstraintLayout h;
        public final /* synthetic */ ImageView i;
        public final /* synthetic */ View j;
        public final /* synthetic */ TextView k;
        public final /* synthetic */ View l;
        public final /* synthetic */ boolean m;

        public e(KakaoTVPlayerView kakaoTVPlayerView, KakaoTVProgressBar kakaoTVProgressBar, View view, PlusVideo plusVideo, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, ImageView imageView3, View view2, TextView textView, View view3, boolean z) {
            this.b = kakaoTVPlayerView;
            this.c = kakaoTVProgressBar;
            this.d = view;
            this.e = plusVideo;
            this.f = imageView;
            this.g = imageView2;
            this.h = constraintLayout;
            this.i = imageView3;
            this.j = view2;
            this.k = textView;
            this.l = view3;
            this.m = z;
        }

        public void onClickPurchase(String purchaseLink) {
            Intrinsics.j(purchaseLink, "purchaseLink");
        }

        public void onLongClickErrorView() {
            FragmentActivity context = this.l.getContext();
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? context : null;
            if (fragmentActivity != null) {
                k kVar = k.this;
                cL.e.o(fragmentActivity, kVar.J(), kVar.getChatLog(), false, false, (e0) null, 48, (Object) null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onMediaTime(long r7, long r9, long r11) {
            /*
                r6 = this;
                super.onMediaTime(r7, r9, r11)
                com.kakao.tv.player.view.KakaoTVPlayerView r9 = r6.b
                kotlin.jvm.internal.Intrinsics.g(r9)
                boolean r9 = FU.j.c(r9)
                r10 = 1
                r0 = 0
                if (r9 == 0) goto L30
                android.view.View r9 = r6.l
                android.content.Context r9 = r9.getContext()
                java.lang.String r1 = "getContext(...)"
                kotlin.jvm.internal.Intrinsics.i(r9, r1)
                android.app.Activity r9 = W40.d.d(r9)
                boolean r1 = r9 instanceof com.kakao.talk.activity.d
                if (r1 == 0) goto L26
                com.kakao.talk.activity.d r9 = (com.kakao.talk.activity.d) r9
                goto L27
            L26:
                r9 = r0
            L27:
                if (r9 == 0) goto L30
                boolean r9 = r9.isActive()
                if (r9 != r10) goto L30
                goto L36
            L30:
                com.kakao.tv.player.view.KakaoTVPlayerView r9 = r6.b
                r1 = 0
                com.kakao.tv.player.view.KakaoTVPlayerView.K3(r9, r1, r10, r0)
            L36:
                com.kakao.talk.bubble.plusleverage.view.content.k r9 = com.kakao.talk.bubble.plusleverage.view.content.k.this
                com.kakao.talk.db.model.chatlog.c r9 = r9.getChatLog()
                if (r9 == 0) goto L41
                r9.getId()
            L41:
                com.kakao.tv.player.view.KakaoTVPlayerView r9 = r6.b
                boolean r9 = r9.n2()
                if (r9 == 0) goto L79
                androidx.constraintlayout.widget.ConstraintLayout r9 = r6.h
                kotlin.jvm.internal.Intrinsics.g(r9)
                int r9 = r9.getVisibility()
                if (r9 != 0) goto L5c
                androidx.constraintlayout.widget.ConstraintLayout r9 = r6.h
                kotlin.jvm.internal.Intrinsics.g(r9)
                s50.h.e(r9)
            L5c:
                android.widget.ImageView r9 = r6.i
                kotlin.jvm.internal.Intrinsics.g(r9)
                int r9 = r9.getVisibility()
                if (r9 != 0) goto L79
                android.widget.ImageView r0 = r6.i
                com.kakao.talk.bubble.plusleverage.view.content.k$e$a r3 = new com.kakao.talk.bubble.plusleverage.view.content.k$e$a
                com.kakao.tv.player.view.KakaoTVPlayerView r9 = r6.b
                androidx.constraintlayout.widget.ConstraintLayout r10 = r6.h
                r3.<init>(r9, r10, r0)
                r4 = 1
                r5 = 0
                r1 = 0
                x60.e.f(r0, r1, r3, r4, r5)
            L79:
                long r11 = r11 - r7
                boolean r7 = r6.m
                if (r7 != 0) goto L8c
                android.widget.TextView r6 = r6.k
                L00.Y0 r7 = L00.Y0.a
                int r8 = (int) r11
                int r8 = r8 / 1000
                java.lang.String r7 = r7.i(r8)
                r6.setText(r7)
            L8c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.view.content.k.e.onMediaTime(long, long, long):void");
        }

        public void onPlaybackRepeat(long oneCycleRunningTimeMilliseconds) {
            super.onPlaybackRepeat(oneCycleRunningTimeMilliseconds);
            C.g gVar = C.g.a;
            com.kakao.talk.db.model.chatlog.c chatLog = k.this.getChatLog();
            Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
            gVar.g(((com.kakao.talk.db.model.chatlog.q) chatLog).getUserId(), this.m, HU.f.a.g3(), true, k.this.getLeverageInfo().getServiceId(), k.this.getLeverageInfo().getDocId(), k.this.getLeverageInfo().p());
        }

        public void onPlayerState(int playerState) {
            super.onPlayerState(playerState);
            Function2<KakaoTVPlayerView, Integer, Unit> function2X1 = k.this.X1();
            if (function2X1 != null) {
                KakaoTVPlayerView kakaoTVPlayerView = this.b;
                Intrinsics.g(kakaoTVPlayerView);
                function2X1.invoke(kakaoTVPlayerView, Integer.valueOf(playerState));
            }
            boolean z = false;
            if (playerState == -1) {
                this.b.hashCode();
                this.d.setClickable(false);
                this.d.setLongClickable(false);
                View view = this.j;
                if (view != null) {
                    s50.h.e(view);
                }
                ImageView imageView = this.g;
                if (imageView != null) {
                    s50.h.e(imageView);
                }
                TextView textView = this.k;
                if (textView != null) {
                    s50.h.e(textView);
                }
                ImageView imageView2 = this.f;
                if (imageView2 != null) {
                    s50.h.e(imageView2);
                }
                ImageView imageView3 = this.i;
                if (imageView3 != null) {
                    EU.b.b(imageView3, 0L, 1, (Object) null);
                }
                ConstraintLayout constraintLayout = this.h;
                if (constraintLayout != null) {
                    s50.h.e(constraintLayout);
                    return;
                }
                return;
            }
            if (playerState == 0) {
                KakaoTVProgressBar kakaoTVProgressBar = this.c;
                Intrinsics.g(kakaoTVProgressBar);
                s50.h.e(kakaoTVProgressBar);
                return;
            }
            if (playerState == 1) {
                KakaoTVProgressBar kakaoTVProgressBar2 = this.c;
                Intrinsics.g(kakaoTVProgressBar2);
                s50.h.o(kakaoTVProgressBar2);
                return;
            }
            if (playerState == 2) {
                KakaoTVProgressBar kakaoTVProgressBar3 = this.c;
                Intrinsics.g(kakaoTVProgressBar3);
                s50.h.e(kakaoTVProgressBar3);
                return;
            }
            if (playerState == 3) {
                this.b.hashCode();
                this.d.setClickable(true);
                this.d.setLongClickable(true);
                if (this.e.j()) {
                    KakaoTVPlayerView kakaoTVPlayerView2 = this.b;
                    if (kakaoTVPlayerView2 != null) {
                        kakaoTVPlayerView2.setResizeMode(4);
                    }
                } else {
                    KakaoTVPlayerView kakaoTVPlayerView3 = this.b;
                    if (kakaoTVPlayerView3 != null) {
                        kakaoTVPlayerView3.setResizeMode(0);
                    }
                }
                ImageView imageView4 = this.f;
                if (imageView4 != null) {
                    s50.h.e(imageView4);
                }
                ImageView imageView5 = this.g;
                if (imageView5 != null) {
                    s50.h.o(imageView5);
                }
                ImageView imageView6 = this.g;
                if (imageView6 != null) {
                    KakaoTVPlayerView kakaoTVPlayerView4 = this.b;
                    if (kakaoTVPlayerView4 != null && kakaoTVPlayerView4.h2()) {
                        z = true;
                    }
                    imageView6.setSelected(z);
                }
                ImageView imageView7 = this.g;
                if (imageView7 != null) {
                    P40.a.a.g(imageView7);
                    return;
                }
                return;
            }
            if (playerState != 4) {
                return;
            }
            this.b.hashCode();
            ConstraintLayout constraintLayout2 = this.h;
            if (constraintLayout2 != null) {
                constraintLayout2.setAlpha(1.0f);
            }
            ConstraintLayout constraintLayout3 = this.h;
            if (constraintLayout3 != null) {
                s50.h.o(constraintLayout3);
            }
            ImageView imageView8 = this.i;
            if (imageView8 != null) {
                imageView8.setAlpha(1.0f);
            }
            ImageView imageView9 = this.i;
            if (imageView9 != null) {
                s50.h.o(imageView9);
            }
            if (Intrinsics.e(this.e.getLive(), Boolean.TRUE)) {
                View view2 = this.j;
                if (view2 != null && view2.getVisibility() != 0) {
                    s50.h.o(this.j);
                }
            } else {
                TextView textView2 = this.k;
                if (textView2 != null && textView2.getVisibility() != 0) {
                    s50.h.o(this.k);
                }
            }
            ImageView imageView10 = this.g;
            if (imageView10 != null) {
                s50.h.e(imageView10);
            }
            ImageView imageView11 = this.f;
            if (imageView11 != null) {
                s50.h.o(imageView11);
            }
        }

        public boolean openLink(String url) {
            Intrinsics.j(url, "url");
            Context context = this.l.getContext();
            Intrinsics.i(context, "getContext(...)");
            cM.o.z(context, url);
            return true;
        }

        /* JADX INFO: compiled from: PlusFeedViewItem.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/k$e$a", "Lx60/a;", "", "onStart", "()V", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements x60.a {
            public final /* synthetic */ KakaoTVPlayerView a;
            public final /* synthetic */ ConstraintLayout b;
            public final /* synthetic */ ImageView c;

            public a(KakaoTVPlayerView kakaoTVPlayerView, ConstraintLayout constraintLayout, ImageView imageView) {
                this.a = kakaoTVPlayerView;
                this.b = constraintLayout;
                this.c = imageView;
            }

            public void a() {
                if (this.a.n2()) {
                    return;
                }
                this.b.setAlpha(1.0f);
                ConstraintLayout constraintLayout = this.b;
                Intrinsics.g(constraintLayout);
                s50.h.o(constraintLayout);
                this.c.setAlpha(1.0f);
                ImageView imageView = this.c;
                Intrinsics.g(imageView);
                s50.h.o(imageView);
            }

            public void onStart() {
            }
        }
    }
}
