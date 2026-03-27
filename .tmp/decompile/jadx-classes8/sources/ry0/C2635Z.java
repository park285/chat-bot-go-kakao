package ry0;

import Bs.d;
import Ci.h;
import FK.i;
import Gs.d;
import IZ.B;
import IZ.B1;
import IZ.C;
import IZ.D;
import IZ.H1;
import IZ.V1;
import IZ.a0;
import Vh.G;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.database.SQLException;
import android.graphics.Bitmap;
import aw.b;
import bs.C1736c;
import com.kakao.talk.activity.main.MainActivity;
import com.kakao.talk.activity.main.chatroom.folderchat.domain.FolderChatException;
import com.kakao.talk.application.App;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.core.loco.f;
import com.kakao.talk.core.loco.g;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.drawer.warehouse.repository.api.request.InviteMembersRequest;
import com.kakao.talk.drawer.warehouse.repository.api.request.LeaveChatRequest;
import com.kakao.talk.drawer.warehouse.repository.api.request.PrivateKeyInfo;
import com.kakao.talk.drawer.warehouse.repository.api.response.InviteResponse;
import com.kakao.talk.loco.exception.LocoArgumentException;
import com.kakao.talk.loco.exception.LocoStatusException;
import com.kakao.talk.loco.net.exception.LocoException;
import com.kakao.talk.log.noncrash.DeleteChatRoomHardException;
import com.kakao.talk.log.noncrash.InvalidMemberException;
import com.kakao.talk.log.noncrash.OpenLinkNonCrashException;
import com.kakao.talk.module.vox.contract.VoxModuleFacade;
import com.kakao.talk.net.okhttp.exception.HttpServerError;
import com.kakao.talk.net.okhttp.exception.TalkStatusError;
import com.kakao.talk.openlink.db.model.OpenLink;
import com.kakao.talk.secret.SecretChatException;
import com.kakao.talk.secret.c;
import com.kakao.talk.util.ImageUtils;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.n;
import cq.ChatInfo;
import cq.ChatRoom;
import cq.Member;
import eA.C1938i;
import eA.C1942m;
import eA.C1946q;
import eq.C1953b;
import eq.C2030w;
import eq.Response;
import hN.q;
import iq.EnumC2825b;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import jp.C2844b;
import jp.EnumC2843a;
import jp.EnumC2845c;
import jp.EnumC2846d;
import jq.m;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import lq.F;
import ls.l;
import ls.s;
import ls.v;
import mf.O3;
import nj.a;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.w;
import rx0.a;
import ry0.A;
import ry0.A0;
import ry0.C0989d;
import ry0.C1064B;
import ry0.C1147l;
import ry0.C1148a;
import ry0.C1165d;
import ry0.C1298d;
import ry0.C1560c;
import ry0.C2635Z;
import ry0.C3093Z;
import ry0.C3230H;
import ry0.EnumC1925a;
import ry0.InterfaceC1137e;
import ry0.InterfaceC1313s;
import ry0.InterfaceC1314t;
import ry0.InterfaceC1569i;
import ry0.LocoArgumentError;
import ry0.LocoStatusError;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.V0;
import ry0.d0;
import ry0.s0;

/* JADX INFO: renamed from: hp.Z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomApiHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lhp/Z;", "", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2635Z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Companion.g b = new Companion.g();
    public static final A c;
    public static final M d;
    public static final M e;

    /* JADX INFO: renamed from: hp.Z$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
    @Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0016\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0010æ\u0001ç\u0001è\u0001é\u0001ê\u0001ë\u0001ì\u0001í\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b$\u0010\u001bJ \u0010%\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0012H\u0002¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010\u001eJ\u0017\u00100\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101J \u00103\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u000202H\u0082@¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\t2\u0006\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u0015H\u0003¢\u0006\u0004\b7\u00108J+\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00062\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010:\u001a\u00020\u0012H\u0003¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\t2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020;0\u0006H\u0003¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020;2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\bC\u0010\u000fJ\u0017\u0010D\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\bD\u0010\u000fJ\u0017\u0010E\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\bE\u0010\u000fJC\u0010K\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u00122\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010J\u001a\u00020\u0015H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\bM\u0010\u000fJ'\u0010R\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P2\u0006\u0010\u0017\u001a\u000202H\u0002¢\u0006\u0004\bR\u0010SJ'\u0010U\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010\u0017\u001a\u0002022\u0006\u0010T\u001a\u00020\u0012H\u0002¢\u0006\u0004\bU\u0010VJ5\u0010Y\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010\u0017\u001a\u0002022\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010X\u001a\u00020\u0012H\u0002¢\u0006\u0004\bY\u0010ZJ\u001f\u0010\\\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010[\u001a\u00020GH\u0002¢\u0006\u0004\b\\\u0010]J=\u0010a\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010^\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u0002022\f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0\u0006H\u0002¢\u0006\u0004\ba\u0010bJ/\u0010c\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010^\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u000202H\u0002¢\u0006\u0004\bc\u0010dJ/\u0010e\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010^\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u000202H\u0002¢\u0006\u0004\be\u0010dJ1\u0010j\u001a\u0004\u0018\u00010g2\u0006\u00106\u001a\u00020\u00152\u0006\u0010f\u001a\u00020\u00072\u0006\u0010h\u001a\u00020g2\u0006\u0010i\u001a\u00020gH\u0002¢\u0006\u0004\bj\u0010kJ-\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00150o2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010m\u001a\u00020l2\u0006\u0010n\u001a\u00020\u0015H\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\bt\u0010uJ\u0018\u0010v\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0087@¢\u0006\u0004\bv\u0010wJ\u001e\u0010y\u001a\u00020\t2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00150xH\u0086@¢\u0006\u0004\by\u0010zJ(\u0010\u007f\u001a\u00020~2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010|\u001a\u00020{2\u0006\u0010}\u001a\u00020{H\u0007¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0004H\u0087@¢\u0006\u0005\b\u0081\u0001\u0010\u001bJ=\u0010\u0085\u0001\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00152\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0012\b\u0002\u0010\u0084\u0001\u001a\u000b\u0012\u0004\u0012\u00020g\u0018\u00010\u0083\u0001H\u0007¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J \u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0086@¢\u0006\u0005\b\u0087\u0001\u0010\u001bJ\u0019\u0010\u0088\u0001\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u0004H\u0007¢\u0006\u0005\b\u0088\u0001\u00101J%\u0010\u008a\u0001\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u0089\u0001\u001a\u00020gH\u0007¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J#\u0010\u008d\u0001\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u008c\u0001\u001a\u00020\u0012¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J#\u0010\u0090\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0007\u0010\u008f\u0001\u001a\u00020\u0012H\u0007¢\u0006\u0006\b\u0090\u0001\u0010\u008e\u0001J<\u0010\u0093\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00122\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u00122\n\b\u0002\u0010|\u001a\u0004\u0018\u00010{H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J)\u0010\u0095\u0001\u001a\u00020\t2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00122\n\b\u0002\u0010|\u001a\u0004\u0018\u00010{H\u0007¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J#\u0010\u0098\u0001\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0007\u0010\u0097\u0001\u001a\u00020gH\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J,\u0010\u009c\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0007\u0010\u009a\u0001\u001a\u00020\u00122\u0007\u0010\u009b\u0001\u001a\u00020\u0012H\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001a\u0010\u009e\u0001\u001a\u00020\t2\u0006\u00106\u001a\u00020\u0015H\u0087@¢\u0006\u0005\b\u009e\u0001\u0010wJB\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0007\u0010\u009f\u0001\u001a\u00020\u00122\u0011\b\u0002\u0010|\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0083\u0001H\u0007¢\u0006\u0006\b \u0001\u0010¡\u0001J4\u0010¦\u0001\u001a\u0007\u0012\u0002\b\u00030¥\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010£\u0001\u001a\u00030¢\u00012\u0007\u0010¤\u0001\u001a\u00020\u0012H\u0007¢\u0006\u0006\b¦\u0001\u0010§\u0001J(\u0010¨\u0001\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010n\u001a\u00020\u00152\u0006\u0010T\u001a\u00020\u0012¢\u0006\u0006\b¨\u0001\u0010©\u0001J&\u0010¬\u0001\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00152\n\u0010«\u0001\u001a\u0005\u0018\u00010ª\u0001H\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J'\u0010®\u0001\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010\u0017\u001a\u0002022\u0006\u0010X\u001a\u00020\u0012¢\u0006\u0005\b®\u0001\u0010VJ(\u0010¯\u0001\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u000202¢\u0006\u0006\b¯\u0001\u0010°\u0001J(\u0010±\u0001\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u000202¢\u0006\u0006\b±\u0001\u0010°\u0001J \u0010²\u0001\u001a\u00020\t2\u0006\u0010O\u001a\u00020N2\u0006\u0010\u0017\u001a\u000202¢\u0006\u0006\b²\u0001\u0010³\u0001J1\u0010µ\u0001\u001a\u0013\u0012\u0006\u0012\u0004\u0018\u00010g\u0012\u0006\u0012\u0004\u0018\u00010g0´\u00012\u0006\u00106\u001a\u00020\u00152\u0006\u0010i\u001a\u00020g¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001e\u0010¸\u0001\u001a\u00020\t2\r\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006¢\u0006\u0005\b¸\u0001\u0010@J\u0017\u0010¹\u0001\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0005\b¹\u0001\u0010\u000fJ-\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\r\u001a\u00020\u00042\r\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006¢\u0006\u0006\b»\u0001\u0010¼\u0001J \u0010¾\u0001\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0007\u0010½\u0001\u001a\u00020\u0015¢\u0006\u0005\b¾\u0001\u00108JY\u0010Ä\u0001\u001a\u0007\u0012\u0002\b\u00030¥\u00012\u0006\u0010\r\u001a\u00020\u00042\u0010\u0010À\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010¿\u00012\u0007\u0010¤\u0001\u001a\u00020\u00122\u0007\u0010Á\u0001\u001a\u00020\u00122\t\b\u0002\u0010Â\u0001\u001a\u00020\u00122\t\b\u0002\u0010Ã\u0001\u001a\u00020\u0012H\u0007¢\u0006\u0006\bÄ\u0001\u0010Å\u0001Jo\u0010È\u0001\u001a\u0007\u0012\u0002\b\u00030¥\u00012\u0006\u0010\r\u001a\u00020\u00042\t\b\u0002\u0010Æ\u0001\u001a\u00020g2\u0010\u0010À\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010¿\u00012\u0007\u0010¤\u0001\u001a\u00020\u00122\u0007\u0010Á\u0001\u001a\u00020\u00122\t\b\u0002\u0010Ç\u0001\u001a\u00020\u00122\t\b\u0002\u0010Â\u0001\u001a\u00020\u00122\t\b\u0002\u0010Ã\u0001\u001a\u00020\u0012H\u0007¢\u0006\u0006\bÈ\u0001\u0010É\u0001J+\u0010Í\u0001\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010Ë\u0001\u001a\u00030Ê\u00012\u0007\u0010Ì\u0001\u001a\u00020\u0012¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J9\u0010Õ\u0001\u001a\u00020\u00122\b\u0010Ð\u0001\u001a\u00030Ï\u00012\u0007\u0010Ñ\u0001\u001a\u00020g2\b\u0010Ó\u0001\u001a\u00030Ò\u00012\u0007\u0010Ô\u0001\u001a\u00020gH\u0086@¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J(\u0010×\u0001\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0015¢\u0006\u0006\b×\u0001\u0010Ø\u0001R\u0017\u0010Ù\u0001\u001a\u00020\u00078\u0002X\u0082T¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0017\u0010Û\u0001\u001a\u00020\u00078\u0002X\u0082T¢\u0006\b\n\u0006\bÛ\u0001\u0010Ú\u0001R\u0018\u0010Ý\u0001\u001a\u00030Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0018\u0010à\u0001\u001a\u00030ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0018\u0010ã\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0018\u0010å\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010ä\u0001¨\u0006î\u0001"}, d2 = {"Lhp/Z$a;", "", "<init>", "()V", "Lhp/t;", "oldChatRoom", "", "", "metaTypes", "", "F0", "(Lhp/t;Ljava/util/List;)V", "f1", "chatRoom", "w1", "(Lhp/t;)V", "Leq/g1;", "response", "", "S0", "(Leq/g1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "chatId", "userIds", "l1", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h1", "(Lhp/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Leq/y;", "r0", "(Lhp/t;Leq/y;)V", "", "localActiveMembers", "remoteActiveMembers", "E0", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "i1", "P0", "(Lhp/t;Leq/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAdOn", "q1", "(Z)V", "Lls/w;", "sharedMetaRevision", "n0", "(Lhp/t;Lls/w;)V", "W0", "preChatRoom", "I0", "(Lhp/t;)J", "", "P", "(Lhp/t;[JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastTokenId", "chatRoomId", "C0", "(JJ)V", "chatRoomIds", "isLeftChatRoom", "Lhp/Z$a$a;", "z0", "(Ljava/util/List;Z)Ljava/util/List;", "list", "y0", "(Ljava/util/List;)V", "v0", "(Lhp/t;)Lhp/Z$a$a;", "o0", "p0", "B0", "isOpenChat", "Lcom/kakao/talk/db/model/Friend;", "updateFriends", "removeFriendIds", "linkId", "s0", "(JZLjava/util/List;Ljava/util/List;J)V", "A0", "Landroid/app/Activity;", "activity", "Ljp/a;", "type", "F1", "(Landroid/app/Activity;Ljp/a;[J)V", "needToCreateNewChat", "B1", "(Landroid/app/Activity;[JZ)V", "unavailableIds", "proceedToNormalGroupChatWhenUnavaliable", "D1", "(Landroid/app/Activity;[JLjava/util/List;Z)V", "member", "x1", "(Landroid/app/Activity;Lcom/kakao/talk/db/model/Friend;)V", "fromPicker", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;", "privateKeyInfos", "O", "(Landroid/app/Activity;ZLhp/t;[JLjava/util/List;)V", "U", "(Landroid/app/Activity;ZLhp/t;[J)V", "h0", "size", "", "suffix", "orgImagePath", "n1", "(JILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "LIp/a;", "feedType", "userId", "", "G0", "(Lhp/t;LIp/a;J)Ljava/util/Set;", "H0", "(Lhp/t;)Z", "e0", "(J)V", "c1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "G1", "(Ljava/lang/Iterable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Runnable;", "afterJob", "failedCallback", "Lry0/A0;", "H1", "(Lhp/t;Ljava/lang/Runnable;Ljava/lang/Runnable;)Lry0/A0;", "g1", "members", "Lkotlin/Function0;", "extraInfo", "V", "(JLjava/util/List;Lkotlin/jvm/functions/Function0;)V", "k1", "t0", "content", "L1", "(Lhp/t;Ljava/lang/String;)V", "pinned", "N1", "(Lhp/t;Z)V", "favorite", "M1", "showResultToast", "hideWaitingDialog", "a0", "(Lhp/t;ZZLjava/lang/Runnable;)V", "c0", "(ZLjava/lang/Runnable;)V", "pushSound", "r1", "(JLjava/lang/String;)V", "hide", "showWaitingDialog", "s1", "(Lhp/t;ZZ)V", "b1", "forceLeave", "w0", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;)Ljava/util/List;", "Lhp/Z$a$d;", "leaveChatWorker", "waiting", "Ljava/util/concurrent/Future;", "K0", "(Lhp/t;Lhp/Z$a$d;Z)Ljava/util/concurrent/Future;", "j0", "(Landroid/app/Activity;JZ)V", "Ljp/c;", "deactivationType", "u0", "(JLjp/c;)V", "l0", "Q", "(Landroid/app/Activity;Lhp/t;[J)V", "S", "f0", "(Landroid/app/Activity;[J)V", "Lkotlin/Pair;", "o1", "(JLjava/lang/String;)Lkotlin/Pair;", "chatIds", "J0", "e1", "memberIds", "D0", "(Lhp/t;Ljava/util/List;)Ljava/util/List;", "logId", "j1", "LIZ/a0$d;", "success", "block", "silence", "isBulkExcludeEnabled", "N0", "(Lhp/t;LIZ/a0$d;ZZZZ)Ljava/util/concurrent/Future;", "reason", "report", "L0", "(Lhp/t;Ljava/lang/String;LIZ/a0$d;ZZZZZ)Ljava/util/concurrent/Future;", "LKl/a;", "category", "isPushAlertEnabled", "p1", "(JLKl/a;Z)V", "Lcom/kakao/talk/db/model/chatlog/c;", "originalChatLog", "modifyMessage", "Lorg/json/JSONObject;", "attachment", "supplement", "m1", "(Lcom/kakao/talk/db/model/chatlog/c;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "X0", "(JIJ)V", "REQ_MEMBER_LIMIT", "I", "SECRET_GROUP_CHAT_UNAVALIABLE_PRESENT_MEMBER_LIMIT", "Lhp/Z$a$g;", "REQ_MEMBER_CACHE", "Lhp/Z$a$g;", "Lry0/A;", "superVisor", "Lry0/A;", "Lry0/M;", "locoScope", "Lry0/M;", "locoAsyncTaskScope", "a", "g", "d", "e", "h", "f", "c", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: hp.Z$a$A */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {309, 310}, m = "processMembers")
        public static final class A extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public Object F;
            public Object G;
            public /* synthetic */ Object H;
            public int J;

            public A(Continuation<? super A> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.H = obj;
                this.J |= Integer.MIN_VALUE;
                return Companion.this.S0(null, this);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$B, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$processPlusChatOnRoomResponse$1", f = "ChatRoomApiHelper.kt", l = {962}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(C2730t c2730t, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = c2730t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    H1 h1 = H1.a;
                    long id = this.D.getId();
                    this.C = 1;
                    if (h1.V(id, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$C, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$processPlusChatOnRoomResponse$2", f = "ChatRoomApiHelper.kt", l = {966}, m = "invokeSuspend")
        public static final class C2636C extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2636C(C2730t c2730t, Continuation<? super C2636C> continuation) {
                super(2, continuation);
                this.D = c2730t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2636C(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    H1 h1 = H1.a;
                    C2730t c2730t = this.D;
                    this.C = 1;
                    if (h1.t(c2730t, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$D, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$requestAction$4", f = "ChatRoomApiHelper.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C2637D extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ long D;
            public final /* synthetic */ int E;
            public final /* synthetic */ long F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2637D(long j, int i, long j2, Continuation<? super C2637D> continuation) {
                super(2, continuation);
                this.D = j;
                this.E = i;
                this.F = j2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2637D(this.D, this.E, this.F, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws LocoArgumentException, LocoStatusException, LocoException, NoWhenBranchMatchedException {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                C1298d c1298d = C1298d.b;
                if (Intrinsics.e(c1298d.L().getValue(), g.a.a)) {
                    C1298d c1298dB = i.b(c1298d);
                    long j = this.D;
                    int i = this.E;
                    Long lE = Boxing.e(this.F);
                    if (0 >= lE.longValue()) {
                        lE = null;
                    }
                    f<C1953b> fVarG = c1298dB.g(j, i, lE);
                    if (fVarG == null) {
                        throw new LocoException();
                    }
                    InterfaceC1314t interfaceC1314tD = f.d(fVarG.getValue());
                    if (interfaceC1314tD != null) {
                        if (interfaceC1314tD instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                        }
                        if (interfaceC1314tD instanceof LocoStatusError) {
                            throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$E, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "Ljava/util/concurrent/Future;", "", "<anonymous>", "(Lry0/M;)Ljava/util/concurrent/Future;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$requestChatInfo$2", f = "ChatRoomApiHelper.kt", l = {1575, 1581}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C2638E extends SuspendLambda implements Function2<ry0.M, Continuation<? super Future<Boolean>>, Object> {
            public Object C;
            public Object D;
            public int E;
            public final /* synthetic */ long F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2638E(long j, Continuation<? super C2638E> continuation) {
                super(2, continuation);
                this.F = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2638E(this.F, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws LocoArgumentException, LocoException, LocoStatusException, NoWhenBranchMatchedException {
                EnumC2843a enumC2843aA;
                tP.b bVar;
                tP.b bVar2;
                Object objF = a.f();
                int i = this.E;
                if (i == 0) {
                    ResultKt.b(obj);
                    f<Response> fVarR = i.b(C1298d.b).r(this.F);
                    if (fVarR != null) {
                        Object value = fVarR.getValue();
                        InterfaceC1314t interfaceC1314tD = f.d(value);
                        if (interfaceC1314tD != null) {
                            if (interfaceC1314tD instanceof LocoArgumentError) {
                                throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                            }
                            if (interfaceC1314tD instanceof LocoStatusError) {
                                throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Response response = (Response) value;
                        if (response != null) {
                            enumC2843aA = EnumC2843a.INSTANCE.a(response.getChatInfo().getType());
                            if (C2844b.p(enumC2843aA) && response.getChatInfo().getLinkId() > 0) {
                                q.y().e().q(response.getChatInfo().getLinkId(), response.getChatInfo().getOpenLinkToken());
                                OpenLink openLinkC = q.y().c(response.getChatInfo().getLinkId());
                                if (openLinkC != null && q.y().x(openLinkC) && Intrinsics.e(openLinkC.W(), Boxing.a(true))) {
                                    q.y().e().b(openLinkC);
                                    throw new LocoException("expired openLink " + openLinkC);
                                }
                            }
                            bVar = new tP.b();
                            ChatInfo chatInfo = response.getChatInfo();
                            this.C = enumC2843aA;
                            this.D = bVar;
                            this.E = 1;
                            obj = bVar.m(chatInfo, true, this);
                            if (obj != objF) {
                            }
                            return objF;
                        }
                    }
                    throw new LocoException();
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar2 = (tP.b) this.C;
                    ResultKt.b(obj);
                    bVar = bVar2;
                    return bVar.f();
                }
                bVar = (tP.b) this.D;
                enumC2843aA = (EnumC2843a) this.C;
                ResultKt.b(obj);
                C2730t c2730t = (C2730t) obj;
                if (c2730t != null) {
                    if (enumC2843aA != null) {
                        C2603J0.x1(C2603J0.INSTANCE.j(), false, enumC2843aA, 1, null);
                    }
                    if (c2730t.H2()) {
                        Bs.d warehouseInfo = em.t.a().i().getWarehouseInfo();
                        long id = c2730t.getId();
                        this.C = bVar;
                        this.D = null;
                        this.E = 2;
                        if (d.a.a(warehouseInfo, id, false, this, 2, null) != objF) {
                            bVar2 = bVar;
                            bVar = bVar2;
                        }
                        return objF;
                    }
                }
                return bVar.f();
            }

            public final Object invoke(ry0.M m, Continuation<? super Future<Boolean>> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$F */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {407, 457, 460}, m = "requestChatMembers")
        public static final class F extends ContinuationImpl {
            public long C;
            public Object D;
            public Object E;
            public Object F;
            public /* synthetic */ Object G;
            public int I;

            public F(Continuation<? super F> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.G = obj;
                this.I |= Integer.MIN_VALUE;
                return Companion.this.c1(0L, this);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$G, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$requestChatMembersForLogin$1", f = "ChatRoomApiHelper.kt", l = {2409}, m = "invokeSuspend")
        public static final class C2639G extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2639G(C2730t c2730t, Continuation<? super C2639G> continuation) {
                super(2, continuation);
                this.D = c2730t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2639G(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    if (EnumC2846d.INSTANCE.a(this.D.s0().F()) == EnumC2846d.CHATDATA && this.D.S() < 10) {
                        if (!(O3.q(this.D) ? this.D.U0().z(this.D.getLinkId()) : l.y(this.D.U0(), false, 1, null)).isEmpty()) {
                            Companion companion = C2635Z.INSTANCE;
                            long id = this.D.getId();
                            this.C = 1;
                            if (companion.c1(id, this) == objF) {
                                return objF;
                            }
                        }
                    }
                    return Unit.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$H */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {543, 544, 547, 556}, m = "requestChatOnRoom")
        public static final class H extends ContinuationImpl {
            public Object C;
            public /* synthetic */ Object D;
            public int F;

            public H(Continuation<? super H> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.D = obj;
                this.F |= Integer.MIN_VALUE;
                return Companion.this.g1(null, this);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$I */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {666, 697}, m = "requestChatOnRoomOpenChat")
        public static final class I extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int G;

            public I(Continuation<? super I> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.G |= Integer.MIN_VALUE;
                return Companion.this.h1(null, this);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$J */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {750, 768}, m = "requestChatOnRoomSecretChat")
        public static final class J extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public /* synthetic */ Object F;
            public int H;

            public J(Continuation<? super J> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.F = obj;
                this.H |= Integer.MIN_VALUE;
                return Companion.this.i1(null, this);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$K */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"hp/Z$a$K", "LFK/g;", "Lcom/kakao/talk/db/model/chatlog/c;", "u", "()Lcom/kakao/talk/db/model/chatlog/c;", "Lcom/kakao/talk/loco/exception/LocoStatusException;", "er", "", "o", "(Lcom/kakao/talk/loco/exception/LocoStatusException;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class K extends FK.g<com.kakao.talk.db.model.chatlog.c> {
            public final /* synthetic */ long d;
            public final /* synthetic */ long e;

            /* JADX INFO: renamed from: hp.Z$a$K$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0382a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[m.values().length];
                    try {
                        iArr[m.InvalidDeleteRequest.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[m.AlreadyDeletedChatLog.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[m.DeletePossibleTimeout.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX INFO: renamed from: hp.Z$a$K$b, reason: from Kotlin metadata */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lcom/kakao/talk/db/model/chatlog/c;", "<anonymous>", "(Lry0/M;)Lcom/kakao/talk/db/model/chatlog/c;"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$requestDeleteToAllMessage$1$doInBackground$chatLog$1", f = "ChatRoomApiHelper.kt", l = {2465}, m = "invokeSuspend")
            public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super com.kakao.talk.db.model.chatlog.c>, Object> {
                public int C;
                public final /* synthetic */ eq.Response D;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public M(eq.Response response, Continuation<? super M> continuation) {
                    super(2, continuation);
                    this.D = response;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new M(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = a.f();
                    int i = this.C;
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                        return obj;
                    }
                    ResultKt.b(obj);
                    IK.i iVar = new IK.i(jq.d.DELETEMSG, this.D.a(), false, 4, (DefaultConstructorMarker) null);
                    this.C = 1;
                    Object objA = F.a.a(iVar, 0L, this, 1, null);
                    return objA == objF ? objF : objA;
                }

                public final Object invoke(ry0.M m, Continuation<? super com.kakao.talk.db.model.chatlog.c> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            public K(long j, long j2) {
                this.d = j;
                this.e = j2;
            }

            public boolean o(LocoStatusException er2) {
                int i;
                Intrinsics.j(er2, "er");
                int i2 = C0382a.a[er2.c().ordinal()];
                if (i2 == 1) {
                    i = 2132019365;
                } else if (i2 == 2) {
                    i = 2132019364;
                } else if (i2 != 3) {
                    i = 0;
                } else {
                    EnumC1925a.C002.action(126).h();
                    i = 2132025798;
                }
                if (i == 0) {
                    return super.o(er2);
                }
                sP.g.s(i, er2.getMessage());
                return true;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public com.kakao.talk.db.model.chatlog.c h() throws Exception {
                f<eq.Response> fVarX = i.b(C1298d.b).x(this.d, this.e);
                if (fVarX != null) {
                    Object value = fVarX.getValue();
                    InterfaceC1314t interfaceC1314tD = f.d(value);
                    if (interfaceC1314tD != null) {
                        if (interfaceC1314tD instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                        }
                        if (interfaceC1314tD instanceof LocoStatusError) {
                            throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    eq.Response response = (eq.Response) value;
                    if (response != null) {
                        com.kakao.talk.db.model.chatlog.c cVar = (com.kakao.talk.db.model.chatlog.c) i.f((CoroutineContext) null, new M(response, null), 1, (Object) null);
                        if (cVar != null) {
                            return cVar;
                        }
                        throw new IllegalStateException("Required value was null.");
                    }
                }
                throw new LocoException();
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$L, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "", "<anonymous>", "(Lry0/M;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$requestMemListAndMembers$2", f = "ChatRoomApiHelper.kt", l = {639, 641}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C2640L extends SuspendLambda implements Function2<ry0.M, Continuation<? super List<? extends Long>>, Object> {
            public Object C;
            public int D;
            public final /* synthetic */ C2730t E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2640L(C2730t c2730t, Continuation<? super C2640L> continuation) {
                super(2, continuation);
                this.E = c2730t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2640L(this.E, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x00ac, code lost:
            
                if (r1.l1(r5, r2, r11) == r0) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x00af, code lost:
            
                r0 = r12;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
            
                if (r1.l1(r5, r4, r11) == r0) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
            
                return r0;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) throws com.kakao.talk.loco.exception.LocoArgumentException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, kotlin.NoWhenBranchMatchedException {
                /*
                    Method dump skipped, instruction units count: 251
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.C2640L.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super List<Long>> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$M, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {368, 380}, m = "requestMembers")
        public static final class C2641M extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public long F;
            public int G;
            public int H;
            public /* synthetic */ Object I;
            public int K;

            public C2641M(Continuation<? super C2641M> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.I = obj;
                this.K |= Integer.MIN_VALUE;
                return Companion.this.l1(0L, null, this);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$N, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$requestModifyMessage$2", f = "ChatRoomApiHelper.kt", l = {2740}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C2642N extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
            public int C;
            public final /* synthetic */ com.kakao.talk.db.model.chatlog.c D;
            public final /* synthetic */ String E;
            public final /* synthetic */ JSONObject F;
            public final /* synthetic */ String G;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2642N(com.kakao.talk.db.model.chatlog.c cVar, String str, JSONObject jSONObject, String str2, Continuation<? super C2642N> continuation) {
                super(2, continuation);
                this.D = cVar;
                this.E = str;
                this.F = jSONObject;
                this.G = str2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2642N(this.D, this.E, this.F, this.G, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws LocoArgumentException, LocoStatusException, LocoException, NoWhenBranchMatchedException {
                Object objF = a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    C1298d c1298dB = i.b(C1298d.b);
                    long chatRoomId = this.D.getChatRoomId();
                    long id = this.D.getId();
                    String str = this.E;
                    String string = this.F.toString();
                    Intrinsics.i(string, "toString(...)");
                    f<eq.Response> fVarA0 = c1298dB.a0(chatRoomId, id, str, string, this.D.getType(), this.G);
                    if (fVarA0 != null) {
                        Object value = fVarA0.getValue();
                        InterfaceC1314t interfaceC1314tD = f.d(value);
                        if (interfaceC1314tD != null) {
                            if (interfaceC1314tD instanceof LocoArgumentError) {
                                throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                            }
                            if (interfaceC1314tD instanceof LocoStatusError) {
                                throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        eq.Response response = (eq.Response) value;
                        if (response != null) {
                            IK.i iVar = new IK.i(jq.d.MODIFYMSG, response.a(), false, 4, (DefaultConstructorMarker) null);
                            this.C = 1;
                            if (F.a.a(iVar, 0L, this, 1, null) == objF) {
                                return objF;
                            }
                        }
                    }
                    throw new LocoException();
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return Boxing.a(true);
            }

            public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$O, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$setHideMemoChat$4", f = "ChatRoomApiHelper.kt", l = {1497, 1521}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C2643O extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;
            public final /* synthetic */ boolean E;
            public final /* synthetic */ boolean F;

            /* JADX INFO: renamed from: hp.Z$a$O$a, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$setHideMemoChat$4$1", f = "ChatRoomApiHelper.kt", l = {}, m = "invokeSuspend")
            public static final class C0383a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ boolean D;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0383a(boolean z, Continuation<? super C0383a> continuation) {
                    super(2, continuation);
                    this.D = z;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0383a(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Activity activityG;
                    a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    if (this.D && (activityG = com.kakao.talk.activity.b.d.a().g()) != null) {
                        C3230H.E(activityG, true, null, null, null, 28, null);
                    }
                    return Unit.a;
                }

                public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            /* JADX INFO: renamed from: hp.Z$a$O$b, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$setHideMemoChat$4$4", f = "ChatRoomApiHelper.kt", l = {1529}, m = "invokeSuspend")
            public static final class C0384b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ C2730t D;
                public final /* synthetic */ boolean E;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0384b(C2730t c2730t, boolean z, Continuation<? super C0384b> continuation) {
                    super(2, continuation);
                    this.D = c2730t;
                    this.E = z;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0384b(this.D, this.E, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = a.f();
                    int i = this.C;
                    if (i == 0) {
                        ResultKt.b(obj);
                        C2681f0.f(this.D.e3(s.a.CHATHIDE, Sz0.d.d(this.E)).q(), null, 1, null);
                        if (this.E) {
                            ph.a aVar = ph.a.a;
                            if (((List) aVar.c().getValue()).contains(Boxing.e(this.D.getId()))) {
                                long id = this.D.getId();
                                this.C = 1;
                                if (aVar.j(id, this) == objF) {
                                    return objF;
                                }
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    C3230H.k();
                    return Unit.a;
                }

                public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2643O(C2730t c2730t, boolean z, boolean z2, Continuation<? super C2643O> continuation) {
                super(2, continuation);
                this.D = c2730t;
                this.E = z;
                this.F = z2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2643O(this.D, this.E, this.F, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
            
                if (ry0.i.g(r9, r1, r8) == r0) goto L21;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) throws com.kakao.talk.loco.exception.LocoArgumentException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, kotlin.NoWhenBranchMatchedException {
                /*
                    r8 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r8.C
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L1f
                    if (r1 == r4) goto L1b
                    if (r1 != r3) goto L13
                    kotlin.ResultKt.b(r9)
                    goto L7d
                L13:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L1b:
                    kotlin.ResultKt.b(r9)
                    goto L36
                L1f:
                    kotlin.ResultKt.b(r9)
                    ry0.J0 r9 = ry0.d0.c()
                    hp.Z$a$O$a r1 = new hp.Z$a$O$a
                    boolean r5 = r8.F
                    r1.<init>(r5, r2)
                    r8.C = r4
                    java.lang.Object r9 = ry0.i.g(r9, r1, r8)
                    if (r9 != r0) goto L36
                    goto L7c
                L36:
                    Xp.d r9 = ry0.C1298d.b
                    Xp.d r9 = FK.i.b(r9)
                    hp.t r1 = r8.D
                    long r4 = r1.getId()
                    ls.s$a r1 = ls.s.a.CHATHIDE
                    java.lang.String r1 = r1.getType()
                    boolean r6 = r8.E
                    java.lang.String r6 = Sz0.d.d(r6)
                    java.lang.String r7 = "toStringTrueFalse(...)"
                    kotlin.jvm.internal.Intrinsics.i(r6, r7)
                    com.kakao.talk.core.loco.f r9 = r9.t0(r4, r1, r6)
                    if (r9 == 0) goto La0
                    java.lang.Object r9 = r9.getValue()
                    Xp.t r1 = com.kakao.talk.core.loco.f.d(r9)
                    if (r1 != 0) goto L80
                    eq.U1 r9 = (eq.Response) r9
                    if (r9 == 0) goto La0
                    ry0.J0 r9 = ry0.d0.c()
                    hp.Z$a$O$b r1 = new hp.Z$a$O$b
                    hp.t r4 = r8.D
                    boolean r5 = r8.E
                    r1.<init>(r4, r5, r2)
                    r8.C = r3
                    java.lang.Object r8 = ry0.i.g(r9, r1, r8)
                    if (r8 != r0) goto L7d
                L7c:
                    return r0
                L7d:
                    kotlin.Unit r8 = kotlin.Unit.a
                    return r8
                L80:
                    boolean r8 = r1 instanceof ry0.LocoArgumentError
                    if (r8 != 0) goto L97
                    boolean r8 = r1 instanceof ry0.LocoStatusError
                    if (r8 == 0) goto L91
                    com.kakao.talk.loco.exception.LocoStatusException$a r8 = com.kakao.talk.loco.exception.LocoStatusException.G
                    Xp.E r1 = (ry0.LocoStatusError) r1
                    com.kakao.talk.loco.exception.LocoStatusException r8 = r8.a(r1)
                    goto L9f
                L91:
                    kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
                    r8.<init>()
                    throw r8
                L97:
                    com.kakao.talk.loco.exception.LocoArgumentException$a r8 = com.kakao.talk.loco.exception.LocoArgumentException.C
                    Xp.e r1 = (ry0.LocoArgumentError) r1
                    com.kakao.talk.loco.exception.LocoArgumentException r8 = r8.a(r1)
                L9f:
                    throw r8
                La0:
                    com.kakao.talk.loco.net.exception.LocoException r8 = new com.kakao.talk.loco.net.exception.LocoException
                    r8.<init>()
                    throw r8
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.C2643O.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$P, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$showAddFriendAndStartSDirectChatDialog$1$1$2", f = "ChatRoomApiHelper.kt", l = {2085}, m = "invokeSuspend")
        public static final class C2644P extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Activity D;
            public final /* synthetic */ long E;
            public final /* synthetic */ Friend F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2644P(Activity activity, long j, Friend friend, Continuation<? super C2644P> continuation) {
                super(2, continuation);
                this.D = activity;
                this.E = j;
                this.F = friend;
            }

            public static final void b(Activity activity, long j) {
                C2635Z.INSTANCE.F1(activity, EnumC2843a.SecretDirect, new long[]{j});
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2644P(this.D, this.E, this.F, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objB;
                Object objF = a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    C3230H.E(this.D, false, null, null, null, 30, null);
                    RA.e eVarT = G.a(App.I.a()).T();
                    long j = this.E;
                    String referrer = cB.a.CHAT_ETC.getReferrer();
                    String strD = this.F.getAccessPermit();
                    this.C = 1;
                    objB = RA.e.b(eVarT, j, referrer, strD, (Long) null, false, this, 24, (Object) null);
                    if (objB == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    objB = ((Result) obj).j();
                }
                Activity activity = this.D;
                long j2 = this.E;
                if (Result.h(objB) && ((Boolean) objB).booleanValue()) {
                    C2635Z.INSTANCE.F1(activity, EnumC2843a.SecretDirect, new long[]{j2});
                }
                final Activity activity2 = this.D;
                final long j3 = this.E;
                Friend friend = this.F;
                TalkStatusError talkStatusErrorE = Result.e(objB);
                if (talkStatusErrorE != null) {
                    if ((talkStatusErrorE instanceof TalkStatusError) && Hq.a.INSTANCE.a(talkStatusErrorE.l().i()) == Hq.a.SUSPECTED_IMPOSTOR) {
                        h.a aVar = h.a;
                        String referrer2 = cB.a.CHAT_ETC.getReferrer();
                        String profileImageUrl = friend.getProfileImageUrl();
                        if (profileImageUrl == null) {
                            profileImageUrl = "";
                        }
                        h.a.q(aVar, activity2, j3, referrer2, 0, profileImageUrl, friend.getAccessPermit(), (Long) null, new Runnable() { // from class: hp.d0
                            @Override // java.lang.Runnable
                            public final void run() {
                                C2635Z.Companion.C2644P.b(activity2, j3);
                            }
                        }, 72, (Object) null);
                    } else {
                        IZ.b.c.a().g(talkStatusErrorE);
                    }
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$Q */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {475}, m = "syncMessageByChatRoomIds")
        public static final class Q extends ContinuationImpl {
            public Object C;
            public Object D;
            public long E;
            public long F;
            public /* synthetic */ Object G;
            public int I;

            public Q(Continuation<? super Q> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.G = obj;
                this.I |= Integer.MIN_VALUE;
                return Companion.this.G1(null, this);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$R, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$syncMessageWithRemoveChatLogs$4", f = "ChatRoomApiHelper.kt", l = {504}, m = "invokeSuspend")
        public static final class C2645R extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ long D;
            public final /* synthetic */ long E;
            public final /* synthetic */ C2730t F;
            public final /* synthetic */ Runnable G;
            public final /* synthetic */ Runnable H;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2645R(long j, long j2, C2730t c2730t, Runnable runnable, Runnable runnable2, Continuation<? super C2645R> continuation) {
                super(2, continuation);
                this.D = j;
                this.E = j2;
                this.F = c2730t;
                this.G = runnable;
                this.H = runnable2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2645R(this.D, this.E, this.F, this.G, this.H, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [hp.k1$a] */
            /* JADX WARN: Type inference failed for: r7v0 */
            /* JADX WARN: Type inference failed for: r7v1 */
            /* JADX WARN: Type inference failed for: r7v10 */
            /* JADX WARN: Type inference failed for: r7v2, types: [hp.Z$a$R] */
            /* JADX WARN: Type inference failed for: r7v4, types: [kotlin.coroutines.Continuation] */
            /* JADX WARN: Type inference failed for: r7v5 */
            /* JADX WARN: Type inference failed for: r7v6 */
            /* JADX WARN: Type inference failed for: r7v7 */
            /* JADX WARN: Type inference failed for: r7v8 */
            /* JADX WARN: Type inference failed for: r7v9 */
            /* JADX WARN: Type inference failed for: r8v0, types: [hp.Z$a$R] */
            /* JADX WARN: Type inference failed for: r8v1 */
            /* JADX WARN: Type inference failed for: r8v10 */
            /* JADX WARN: Type inference failed for: r8v2 */
            /* JADX WARN: Type inference failed for: r8v4 */
            /* JADX WARN: Type inference failed for: r8v8, types: [boolean] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend(Object obj) {
                ?? r7;
                ?? r8;
                ?? r72;
                Object objF = a.f();
                int i = this.C;
                try {
                } catch (Exception unused) {
                    r7 = this;
                }
                if (i == 0) {
                    ResultKt.b(obj);
                    long j = this.D;
                    long j2 = this.E;
                    if (j <= j2) {
                        this.G.run();
                        return Unit.a;
                    }
                    ?? r1 = C2697k1.INSTANCE;
                    C2730t c2730t = this.F;
                    this.C = 1;
                    r7 = this;
                    try {
                        obj = r1.e(c2730t, j2, j, r7);
                        r7 = r7;
                        if (obj == objF) {
                            return objF;
                        }
                    } catch (Exception unused2) {
                        r8 = 0;
                        r72 = r7;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    r7 = this;
                }
                this = ((Boolean) obj).booleanValue();
                r72 = r7;
                r8 = this;
                if (r8 != 0) {
                    r72.G.run();
                } else {
                    r72.H.run();
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhp/Z$a$a;", "", "Lhp/t;", "chatRoom", "", "Lcom/kakao/talk/db/model/Friend;", "updateTargetFriends", "", "removeTargetFriendIds", "<init>", "(Lhp/t;Ljava/util/List;Ljava/util/List;)V", "a", "Lhp/t;", "()Lhp/t;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0385a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final C2730t chatRoom;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final List<Friend> updateTargetFriends;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final List<Long> removeTargetFriendIds;

            /* JADX WARN: Multi-variable type inference failed */
            public C0385a(C2730t c2730t, List<? extends Friend> list, List<Long> list2) {
                Intrinsics.j(c2730t, "chatRoom");
                Intrinsics.j(list, "updateTargetFriends");
                Intrinsics.j(list2, "removeTargetFriendIds");
                this.chatRoom = c2730t;
                this.updateTargetFriends = list;
                this.removeTargetFriendIds = list2;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final C2730t getChatRoom() {
                return this.chatRoom;
            }

            public final List<Long> b() {
                return this.removeTargetFriendIds;
            }

            public final List<Friend> c() {
                return this.updateTargetFriends;
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$b */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lhp/Z$a$b;", "Lhp/Z$a$f;", "Lhp/t;", "chatRoom", "LIZ/a0$d;", "resultListener", "<init>", "(Lhp/t;LIZ/a0$d;)V", "", "e", "()J", "LFK/g;", "", "b", "()LFK/g;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b extends AbstractC2646f {

            /* JADX INFO: renamed from: hp.Z$a$b$a, reason: from Kotlin metadata */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$DeleteLinkAndLeaveChatWorker$generateTask$1", f = "ChatRoomApiHelper.kt", l = {}, m = "invokeSuspend")
            public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;

                public M(Continuation<? super M> continuation) {
                    super(2, continuation);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return b.this.new M(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    VoxModuleFacade.b.b(yM.t.O(), b.this.getChatRoom().getId(), false, 2, (Object) null);
                    return Unit.a;
                }

                public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2730t c2730t, a0.d<C2730t> dVar) {
                super(c2730t, dVar);
                Intrinsics.j(c2730t, "chatRoom");
            }

            public static final void h(b bVar) {
                a0.d<C2730t> dVarD = bVar.d();
                if (dVarD != null) {
                    dVarD.onResult(bVar.getChatRoom());
                }
            }

            @Override // ry0.C2635Z.Companion.d
            public FK.g<Boolean> b() {
                i.f((CoroutineContext) null, new M(null), 1, (Object) null);
                q.y().n().g(getChatRoom().getLinkId(), new Runnable() { // from class: hp.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2635Z.Companion.b.h(this.C);
                    }
                });
                return null;
            }

            @Override // ry0.C2635Z.Companion.d
            public long e() throws Exception {
                return -1L;
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$c */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lhp/Z$a$c;", "Lhp/Z$a$f;", "Lhp/t;", "chatRoom", "LIZ/a0$d;", "resultListener", "<init>", "(Lhp/t;LIZ/a0$d;)V", "", "e", "()J", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c extends AbstractC2646f {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C2730t c2730t, a0.d<C2730t> dVar) {
                super(c2730t, dVar);
                Intrinsics.j(c2730t, "chatRoom");
            }

            @Override // ry0.C2635Z.Companion.d
            public long e() throws Exception {
                return q.y().e().p(getChatRoom()).getLastTokenId();
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$d */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lhp/Z$a$d;", "", "Lhp/t;", "chatRoom", "LIZ/a0$d;", "resultListener", "<init>", "(Lhp/t;LIZ/a0$d;)V", "", "f", "()Z", "", "e", "()J", "LFK/g;", "b", "()LFK/g;", "", "a", "()V", "Lhp/t;", "c", "()Lhp/t;", "LIZ/a0$d;", "d", "()LIZ/a0$d;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final C2730t chatRoom;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final a0.d<C2730t> resultListener;

            /* JADX INFO: renamed from: hp.Z$a$d$a, reason: from Kotlin metadata */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$LeaveChatWorker$excludeChatIdFromFolder$1", f = "ChatRoomApiHelper.kt", l = {2600}, m = "invokeSuspend")
            public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;

                public M(Continuation<? super M> continuation) {
                    super(2, continuation);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return d.this.new M(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object objF = a.f();
                    int i = this.C;
                    try {
                        if (i == 0) {
                            ResultKt.b(obj);
                            mj.a aVar = mj.a.a;
                            List listListOf = kotlin.collections.i.listOf(Boxing.e(d.this.getChatRoom().getId()));
                            this.C = 1;
                            if (aVar.q(listListOf, this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.b(obj);
                        }
                    } catch (FolderChatException e) {
                        Aj.b.a.h(e, new a.a("ChatRoomApiHelper::leaveChatRoom"), (Function1) null);
                    }
                    return Unit.a;
                }

                public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            /* JADX INFO: renamed from: hp.Z$a$d$b */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"hp/Z$a$d$b", "LFK/g;", "", "u", "()Ljava/lang/Boolean;", "response", "", "v", "(Ljava/lang/Boolean;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class b extends FK.g<Boolean> {
                public b() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
                /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                public Boolean h() throws Exception {
                    try {
                        VoxModuleFacade.b.b(yM.t.O(), d.this.getChatRoom().getId(), false, 2, (Object) null);
                        C2635Z.INSTANCE.C0(d.this.e(), d.this.getChatRoom().getId());
                    } catch (Exception e) {
                        throw e;
                    } catch (LocoStatusException e2) {
                        if (e2.c() != m.ChatNotFound) {
                            throw e2;
                        }
                        C2635Z.INSTANCE.C0(d.this.getChatRoom().getLastLogId(), d.this.getChatRoom().getId());
                    }
                    return Boolean.TRUE;
                }

                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public void n(Boolean response) {
                    a0.d<C2730t> dVarD;
                    if (!Intrinsics.e(response, Boolean.TRUE) || (dVarD = d.this.d()) == null) {
                        return;
                    }
                    dVarD.onResult(d.this.getChatRoom());
                }
            }

            public d(C2730t c2730t, a0.d<C2730t> dVar) {
                Intrinsics.j(c2730t, "chatRoom");
                this.chatRoom = c2730t;
                this.resultListener = dVar;
            }

            public final void a() {
                i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
            }

            public FK.g<Boolean> b() {
                return new b();
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final C2730t getChatRoom() {
                return this.chatRoom;
            }

            public final a0.d<C2730t> d() {
                return this.resultListener;
            }

            public abstract long e() throws Exception;

            public abstract boolean f();
        }

        /* JADX INFO: renamed from: hp.Z$a$e */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lhp/Z$a$e;", "Lhp/Z$a$d;", "Lhp/t;", "chatRoom", "LIZ/a0$d;", "resultListener", "", "block", "silence", "", "reason", "report", "isBulkExcludeEnabled", "<init>", "(Lhp/t;LIZ/a0$d;ZZLjava/lang/String;ZZ)V", "f", "()Z", "", "e", "()J", "c", "Z", "d", "Ljava/lang/String;", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class e extends d {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final boolean block;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final boolean silence;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public final String reason;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            public final boolean report;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final boolean isBulkExcludeEnabled;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C2730t c2730t, a0.d<C2730t> dVar, boolean z, boolean z2, String str, boolean z3, boolean z4) {
                super(c2730t, dVar);
                Intrinsics.j(c2730t, "chatRoom");
                Intrinsics.j(str, "reason");
                this.block = z;
                this.silence = z2;
                this.reason = str;
                this.report = z3;
                this.isBulkExcludeEnabled = z4;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // ry0.C2635Z.Companion.d
            public long e() throws Exception {
                q.B().a(getChatRoom());
                String strD = EnumC2843a.INSTANCE.d(getChatRoom());
                String strValueOf = String.valueOf(System.currentTimeMillis());
                C1298d c1298dB = i.b(C1298d.b);
                long id = getChatRoom().getId();
                boolean z = this.block;
                String str = strD + "|" + strValueOf + "|" + this.reason;
                Long lValueOf = Long.valueOf(getChatRoom().getLinkId());
                if (!this.report) {
                    lValueOf = null;
                }
                f<eq.Response> fVarT = c1298dB.T(id, z, str, lValueOf, this.silence);
                if (fVarT != null) {
                    Object value = fVarT.getValue();
                    InterfaceC1314t interfaceC1314tD = f.d(value);
                    if (interfaceC1314tD != null) {
                        if (interfaceC1314tD instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                        }
                        if (interfaceC1314tD instanceof LocoStatusError) {
                            throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    eq.Response response = (eq.Response) value;
                    if (!this.isBulkExcludeEnabled && !O3.q(getChatRoom())) {
                        a();
                    }
                    if (response != null) {
                        return response.getLastTokenId();
                    }
                }
                throw new LocoException();
            }

            @Override // ry0.C2635Z.Companion.d
            public boolean f() {
                return true;
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$f, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lhp/Z$a$f;", "Lhp/Z$a$d;", "Lhp/t;", "chatRoom", "LIZ/a0$d;", "resultListener", "<init>", "(Lhp/t;LIZ/a0$d;)V", "", "f", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class AbstractC2646f extends d {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AbstractC2646f(C2730t c2730t, a0.d<C2730t> dVar) {
                super(c2730t, dVar);
                Intrinsics.j(c2730t, "chatRoom");
            }

            @Override // ry0.C2635Z.Companion.d
            public boolean f() {
                return C2844b.p(getChatRoom().y1());
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$g */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010#\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\f\u0010\rR&\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0012"}, d2 = {"Lhp/Z$a$g;", "", "<init>", "()V", "", "chatId", "", "userIds", "", "a", "(JLjava/util/List;)Z", "", "b", "(JLjava/util/List;)V", "", "", "Ljava/util/Map;", "cacheMap", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Map<Long, Set<Long>> cacheMap = new HashMap();

            public final synchronized boolean a(long chatId, List<Long> userIds) {
                boolean z;
                try {
                    Intrinsics.j(userIds, "userIds");
                    Set<Long> set = this.cacheMap.get(Long.valueOf(chatId));
                    z = true;
                    if (set == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(userIds);
                        this.cacheMap.put(Long.valueOf(chatId), hashSet);
                    } else if (set.containsAll(userIds)) {
                        z = false;
                    } else {
                        set.addAll(userIds);
                    }
                } finally {
                }
                return z;
            }

            public final synchronized void b(long chatId, List<Long> userIds) {
                Intrinsics.j(userIds, "userIds");
                Set<Long> set = this.cacheMap.get(Long.valueOf(chatId));
                if (set != null) {
                    set.removeAll(userIds);
                    if (set.size() == 0) {
                        this.cacheMap.remove(Long.valueOf(chatId));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$h, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B;\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lhp/Z$a$h;", "Lhp/Z$a$d;", "Lhp/t;", "chatRoom", "LIZ/a0$d;", "resultListener", "", "block", "silence", "isBulkExcludeEnabled", "<init>", "(Lhp/t;LIZ/a0$d;ZZZ)V", "f", "()Z", "", "e", "()J", "c", "Z", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C2647h extends d {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final boolean block;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final boolean silence;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            public final boolean isBulkExcludeEnabled;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2647h(C2730t c2730t, a0.d<C2730t> dVar, boolean z, boolean z2, boolean z3) {
                super(c2730t, dVar);
                Intrinsics.j(c2730t, "chatRoom");
                this.block = z;
                this.silence = z2;
                this.isBulkExcludeEnabled = z3;
            }

            @Override // ry0.C2635Z.Companion.d
            public long e() throws Exception {
                boolean zG;
                String strOptString;
                boolean z = false;
                try {
                    w wVarExecute = em.t.a().i().getWarehouseModuleUtils().E(getChatRoom().getId(), String.valueOf(C0989d.a(Kp.b.a).getUserId()), new LeaveChatRequest(this.block, this.silence)).execute();
                    Intrinsics.i(wVarExecute, "execute(...)");
                    zG = wVarExecute.g();
                    if (zG) {
                        try {
                            if (!this.isBulkExcludeEnabled && !O3.q(getChatRoom())) {
                                a();
                            }
                        } catch (HttpServerError e) {
                            e = e;
                            if (e.c() == 404 || e.c() == 400) {
                                try {
                                    strOptString = new JSONObject(e.d()).optString("code");
                                } catch (Exception unused) {
                                    strOptString = "";
                                }
                                if ((e.c() == 404 && Intrinsics.e(strOptString, "90001")) || (e.c() == 400 && Intrinsics.e(strOptString, "100401"))) {
                                    z = true;
                                }
                            }
                        }
                    }
                } catch (HttpServerError e2) {
                    e = e2;
                    zG = false;
                }
                if (zG || z) {
                    return 0L;
                }
                throw new Exception("Failed to request");
            }

            @Override // ry0.C2635Z.Companion.d
            public boolean f() {
                return getChatRoom().H2();
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$i, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C2648i {
            public static final /* synthetic */ int[] a;
            public static final /* synthetic */ int[] b;
            public static final /* synthetic */ int[] c;

            static {
                int[] iArr = new int[m.values().length];
                try {
                    iArr[m.ChatNotFound.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[m.ChatOnTooLate.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[m.SecretChatUnderMaintenance.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
                int[] iArr2 = new int[c.a.values().length];
                try {
                    iArr2[c.a.OK.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[c.a.CHECK_FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[c.a.NOT_OK_ME.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[c.a.NOT_OK_OTHER.ordinal()] = 4;
                } catch (NoSuchFieldError unused7) {
                }
                b = iArr2;
                int[] iArr3 = new int[EnumC2843a.values().length];
                try {
                    iArr3[EnumC2843a.NormalDirect.ordinal()] = 1;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr3[EnumC2843a.NormalMulti.ordinal()] = 2;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr3[EnumC2843a.SecretDirect.ordinal()] = 3;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr3[EnumC2843a.SecretMulti.ordinal()] = 4;
                } catch (NoSuchFieldError unused11) {
                }
                c = iArr3;
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$j, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"hp/Z$a$j", "Lretrofit2/f;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/InviteResponse;", "Lretrofit2/d;", "call", "Lretrofit2/w;", "response", "", "onResponse", "(Lretrofit2/d;Lretrofit2/w;)V", "", "t", "onFailure", "(Lretrofit2/d;Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C2649j implements retrofit2.f<InviteResponse> {
            public final /* synthetic */ Activity C;
            public final /* synthetic */ boolean D;

            public C2649j(Activity activity, boolean z) {
                this.C = activity;
                this.D = z;
            }

            public static final Unit b(boolean z, Activity activity, Dialog dialog, Object obj) {
                Intrinsics.j(dialog, "<unused var>");
                if (z) {
                    Intent intent = new Intent();
                    intent.putExtra("isNewChatRoom", false);
                    activity.setResult(-1, intent);
                    activity.finish();
                }
                return Unit.a;
            }

            public void onFailure(retrofit2.d<InviteResponse> call, Throwable t) {
                Intrinsics.j(call, "call");
                Intrinsics.j(t, "t");
                d.a.a(em.t.a().i().getWarehouseModuleUtils(), t, false, null, 4, null);
            }

            public void onResponse(retrofit2.d<InviteResponse> call, w<InviteResponse> response) {
                Intrinsics.j(call, "call");
                Intrinsics.j(response, "response");
                InviteResponse inviteResponse = (InviteResponse) response.a();
                String warningMsg = inviteResponse != null ? inviteResponse.getWarningMsg() : null;
                if (warningMsg != null && !StringsKt__StringsKt.z0(warningMsg)) {
                    b.a aVarF = b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, this.C, null, 2, null).F(warningMsg);
                    final boolean z = this.D;
                    final Activity activity = this.C;
                    aVarF.S(2132017165, new Function2() { // from class: hp.b0
                        public final Object invoke(Object obj, Object obj2) {
                            return C2635Z.Companion.C2649j.b(z, activity, (Dialog) obj, obj2);
                        }
                    }).o(false).k0();
                    return;
                }
                if (this.D) {
                    Intent intent = new Intent();
                    intent.putExtra("isNewChatRoom", false);
                    this.C.setResult(-1, intent);
                    this.C.finish();
                }
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$k, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {1264}, m = "addChatMembers")
        public static final class C2650k extends ContinuationImpl {
            public /* synthetic */ Object C;
            public int E;

            public C2650k(Continuation<? super C2650k> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.C = obj;
                this.E |= Integer.MIN_VALUE;
                return Companion.this.P(null, null, this);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$l, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$addTaskForAddChatMembers$1", f = "ChatRoomApiHelper.kt", l = {2217, 2218}, m = "invokeSuspend")
        public static final class C2651l extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;
            public final /* synthetic */ long[] E;
            public final /* synthetic */ boolean F;
            public final /* synthetic */ Activity G;

            /* JADX INFO: renamed from: hp.Z$a$l$a, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$addTaskForAddChatMembers$1$1", f = "ChatRoomApiHelper.kt", l = {}, m = "invokeSuspend")
            public static final class C0386a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ Activity E;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0386a(boolean z, Activity activity, Continuation<? super C0386a> continuation) {
                    super(2, continuation);
                    this.D = z;
                    this.E = activity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0386a(this.D, this.E, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    rx0.a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    if (this.D) {
                        Intent intent = new Intent();
                        intent.putExtra("isNewChatRoom", false);
                        this.E.setResult(-1, intent);
                        this.E.finish();
                    }
                    return Unit.a;
                }

                public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2651l(C2730t c2730t, long[] jArr, boolean z, Activity activity, Continuation<? super C2651l> continuation) {
                super(2, continuation);
                this.D = c2730t;
                this.E = jArr;
                this.F = z;
                this.G = activity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2651l(this.D, this.E, this.F, this.G, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
            
                if (ry0.i.g(r7, r1, r6) == r0) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r6.C
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.b(r7)
                    goto L47
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    kotlin.ResultKt.b(r7)
                    goto L30
                L1e:
                    kotlin.ResultKt.b(r7)
                    hp.Z$a r7 = ry0.C2635Z.INSTANCE
                    hp.t r1 = r6.D
                    long[] r4 = r6.E
                    r6.C = r3
                    java.lang.Object r7 = ry0.C2635Z.Companion.E(r7, r1, r4, r6)
                    if (r7 != r0) goto L30
                    goto L46
                L30:
                    ry0.J0 r7 = ry0.d0.c()
                    hp.Z$a$l$a r1 = new hp.Z$a$l$a
                    boolean r3 = r6.F
                    android.app.Activity r4 = r6.G
                    r5 = 0
                    r1.<init>(r3, r4, r5)
                    r6.C = r2
                    java.lang.Object r6 = ry0.i.g(r7, r1, r6)
                    if (r6 != r0) goto L47
                L46:
                    return r0
                L47:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.C2651l.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$m, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$asyncRequestMembers$4", f = "ChatRoomApiHelper.kt", l = {605}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C2652m extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ List<Long> D;
            public final /* synthetic */ long E;
            public final /* synthetic */ Function0<String> F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2652m(List<Long> list, long j, Function0<String> function0, Continuation<? super C2652m> continuation) {
                super(2, continuation);
                this.D = list;
                this.E = j;
                this.F = function0;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2652m(this.D, this.E, this.F, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    List<Long> list = this.D;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (((Number) obj2).longValue() > 0) {
                            arrayList.add(obj2);
                        } else {
                            arrayList2.add(obj2);
                        }
                    }
                    Pair pair = new Pair(arrayList, arrayList2);
                    List list2 = (List) pair.c();
                    List list3 = (List) pair.d();
                    if (!list3.isEmpty()) {
                        C1560c.a.k().invoke(InvalidMemberException.C.a(this.E, list3, this.F));
                    }
                    if (!list2.isEmpty()) {
                        Companion companion = C2635Z.INSTANCE;
                        long j = this.E;
                        this.C = 1;
                        if (companion.l1(j, list2, this) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$n, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$changeAlarmSetting$1$1", f = "ChatRoomApiHelper.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class C2653n extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;
            public final /* synthetic */ boolean E;
            public final /* synthetic */ boolean F;
            public final /* synthetic */ Runnable G;
            public final /* synthetic */ boolean H;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2653n(C2730t c2730t, boolean z, boolean z2, Runnable runnable, boolean z3, Continuation<? super C2653n> continuation) {
                super(2, continuation);
                this.D = c2730t;
                this.E = z;
                this.F = z2;
                this.G = runnable;
                this.H = z3;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2653n(this.D, this.E, this.F, this.G, this.H, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws LocoArgumentException, LocoStatusException, LocoException, NoWhenBranchMatchedException {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                f<eq.Response> fVarI0 = i.b(C1298d.b).I0(this.D.getId(), Boxing.a(this.E), null);
                if (fVarI0 != null) {
                    Object value = fVarI0.getValue();
                    InterfaceC1314t interfaceC1314tD = f.d(value);
                    if (interfaceC1314tD != null) {
                        if (interfaceC1314tD instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                        }
                        if (interfaceC1314tD instanceof LocoStatusError) {
                            throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    if (((eq.Response) value) != null) {
                        C2681f0.f(this.D.q3(this.E), null, 1, null);
                        if (this.F) {
                            if (this.D.s0().W()) {
                                C3093Z.g(2132026429, 0, null, 0L, 14, null);
                            } else {
                                C3093Z.g(2132026428, 0, null, 0L, 14, null);
                            }
                        }
                        Tp.a.a.b(new C1938i(3, null, 2, null));
                        Runnable runnable = this.G;
                        if (runnable != null) {
                            runnable.run();
                        }
                        if (this.H) {
                            C3230H.n();
                        }
                        return Unit.a;
                    }
                }
                throw new LocoException();
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$o, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$changeExpiringMediaAlarm$1", f = "ChatRoomApiHelper.kt", l = {1439, 1443}, m = "invokeSuspend")
        public static final class C2654o extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public int D;
            public final /* synthetic */ boolean E;
            public final /* synthetic */ Runnable F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2654o(boolean z, Runnable runnable, Continuation<? super C2654o> continuation) {
                super(2, continuation);
                this.E = z;
                this.F = runnable;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2654o(this.E, this.F, continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    r17 = this;
                    r0 = r17
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L24
                    if (r2 == r4) goto L1e
                    if (r2 != r3) goto L16
                    int r1 = r0.C
                    kotlin.ResultKt.b(r18)
                    goto L47
                L16:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L1e:
                    kotlin.ResultKt.b(r18)
                    r2 = r18
                    goto L32
                L24:
                    kotlin.ResultKt.b(r18)
                    Vt.g r2 = ry0.C1155g.C
                    r0.D = r4
                    java.lang.Object r2 = r2.t(r0)
                    if (r2 != r1) goto L32
                    goto L45
                L32:
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r2 = r2.booleanValue()
                    r2 = r2 ^ r4
                    Vt.g r4 = ry0.C1155g.C
                    r0.C = r2
                    r0.D = r3
                    java.lang.Object r3 = r4.D(r2, r0)
                    if (r3 != r1) goto L46
                L45:
                    return r1
                L46:
                    r1 = r2
                L47:
                    TP.c r2 = TP.c.a
                    r2.g()
                    boolean r2 = r0.E
                    if (r2 == 0) goto L6e
                    if (r1 == 0) goto L60
                    r8 = 14
                    r9 = 0
                    r3 = 2132026429(0x7f14243d, float:1.969139E38)
                    r4 = 0
                    r5 = 0
                    r6 = 0
                    ry0.C3093Z.g(r3, r4, r5, r6, r8, r9)
                    goto L6e
                L60:
                    r15 = 14
                    r16 = 0
                    r10 = 2132026428(0x7f14243c, float:1.9691388E38)
                    r11 = 0
                    r12 = 0
                    r13 = 0
                    ry0.C3093Z.g(r10, r11, r12, r13, r15, r16)
                L6e:
                    java.lang.Runnable r0 = r0.F
                    if (r0 == 0) goto L75
                    r0.run()
                L75:
                    kotlin.Unit r0 = kotlin.Unit.a
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.C2654o.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$p, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$chatOff$2", f = "ChatRoomApiHelper.kt", l = {282}, m = "invokeSuspend")
        public static final class C2655p extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ long D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2655p(long j, Continuation<? super C2655p> continuation) {
                super(2, continuation);
                this.D = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2655p(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(this.D);
                    if (c2730tD0 == null) {
                        return Unit.a;
                    }
                    bK.f fVarA = bK.l.a();
                    long lastReadLogId = c2730tD0.getLastReadLogId();
                    this.C = 1;
                    if (fVarA.q(c2730tD0, lastReadLogId, true, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$q, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$clearSecondaryDbOfChatRoom$1", f = "ChatRoomApiHelper.kt", l = {1762, 1764}, m = "invokeSuspend")
        public static final class C2656q extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ boolean D;
            public final /* synthetic */ List<Long> E;
            public final /* synthetic */ long F;
            public final /* synthetic */ long G;
            public final /* synthetic */ List<Friend> H;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C2656q(boolean z, List<Long> list, long j, long j2, List<? extends Friend> list2, Continuation<? super C2656q> continuation) {
                super(2, continuation);
                this.D = z;
                this.E = list;
                this.F = j;
                this.G = j2;
                this.H = list2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2656q(this.D, this.E, this.F, this.G, this.H, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
            
                if (r12 == r0) goto L18;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
            
                if (r11.x(r12, r1, r10) == r0) goto L18;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r11.C
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L26
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    kotlin.ResultKt.b(r12)
                    r10 = r11
                    goto L57
                L13:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L1b:
                    kotlin.ResultKt.b(r12)
                    kotlin.Result r12 = (kotlin.Result) r12
                    java.lang.Object r12 = r12.j()
                    r10 = r11
                    goto L3f
                L26:
                    kotlin.ResultKt.b(r12)
                    boolean r12 = r11.D
                    if (r12 == 0) goto L43
                    IZ.B1 r4 = IZ.B1.a
                    java.util.List<java.lang.Long> r5 = r11.E
                    long r6 = r11.F
                    long r8 = r11.G
                    r11.C = r3
                    r10 = r11
                    java.lang.Object r12 = r4.u(r5, r6, r8, r10)
                    if (r12 != r0) goto L3f
                    goto L56
                L3f:
                    kotlin.Result.a(r12)
                    goto L57
                L43:
                    r10 = r11
                    IZ.C r11 = IZ.C.a
                    java.util.List<com.kakao.talk.db.model.Friend> r12 = r10.H
                    java.util.Collection r12 = (java.util.Collection) r12
                    java.util.List<java.lang.Long> r1 = r10.E
                    java.util.Collection r1 = (java.util.Collection) r1
                    r10.C = r2
                    java.lang.Object r11 = r11.x(r12, r1, r10)
                    if (r11 != r0) goto L57
                L56:
                    return r0
                L57:
                    gs.q r11 = ry0.C2556q.a
                    long r0 = r10.F
                    r11.k(r0)
                    gN.e r11 = hN.q.r()
                    long r0 = r10.F
                    r11.a(r0)
                    js.d r11 = js.d.a
                    long r0 = r10.F
                    r11.a(r0)
                    kotlin.Unit r11 = kotlin.Unit.a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.C2656q.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$r, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$createChatRoom$10$1", f = "ChatRoomApiHelper.kt", l = {1079, 1081}, m = "invokeSuspend")
        public static final class C2657r extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;
            public final /* synthetic */ ChatRoom E;
            public final /* synthetic */ Ref.ObjectRef<C2730t> F;

            /* JADX INFO: renamed from: hp.Z$a$r$a, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$createChatRoom$10$1$1", f = "ChatRoomApiHelper.kt", l = {}, m = "invokeSuspend")
            public static final class C0387a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ C2730t D;
                public final /* synthetic */ Ref.ObjectRef<C2730t> E;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0387a(C2730t c2730t, Ref.ObjectRef<C2730t> objectRef, Continuation<? super C0387a> continuation) {
                    super(2, continuation);
                    this.D = c2730t;
                    this.E = objectRef;
                }

                public static final void b(Ref.ObjectRef objectRef) {
                    Tp.a aVar = Tp.a.a;
                    List listListOf = kotlin.collections.i.listOf(Long.valueOf(((C2730t) objectRef.C).getId()));
                    Boolean bool = Boolean.TRUE;
                    aVar.b(new C1938i(26, new Triple(listListOf, bool, bool)));
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0387a(this.D, this.E, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    rx0.a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    C2681f0 c2681f0M3 = this.D.m3(EnumC2843a.NormalDirect);
                    final Ref.ObjectRef<C2730t> objectRef = this.E;
                    c2681f0M3.e(new Runnable() { // from class: hp.c0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2635Z.Companion.C2657r.C0387a.b(objectRef);
                        }
                    });
                    return Unit.a;
                }

                public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                    return create(m, continuation).invokeSuspend(Unit.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2657r(C2730t c2730t, ChatRoom chatRoom, Ref.ObjectRef<C2730t> objectRef, Continuation<? super C2657r> continuation) {
                super(2, continuation);
                this.D = c2730t;
                this.E = chatRoom;
                this.F = objectRef;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2657r(this.D, this.E, this.F, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x00a4, code lost:
            
                if (ry0.i.g(r1, r2, r12) == r0) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r12.C
                    r2 = 1
                    r3 = 2
                    if (r1 == 0) goto L1f
                    if (r1 == r2) goto L1b
                    if (r1 != r3) goto L13
                    kotlin.ResultKt.b(r13)
                    goto La7
                L13:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L1b:
                    kotlin.ResultKt.b(r13)
                    goto L33
                L1f:
                    kotlin.ResultKt.b(r13)
                    com.kakao.talk.db.model.chatlog.d r13 = com.kakao.talk.db.model.chatlog.d.a
                    hp.t r1 = r12.D
                    long r4 = r1.getId()
                    r12.C = r2
                    java.lang.Object r13 = r13.j0(r4, r12)
                    if (r13 != r0) goto L33
                    goto La6
                L33:
                    java.lang.Number r13 = (java.lang.Number) r13
                    int r13 = r13.intValue()
                    Zq.c r1 = ry0.C1560c.a
                    Zq.i r1 = r1.j()
                    com.kakao.talk.core.exception.NonCrashLogException r2 = new com.kakao.talk.core.exception.NonCrashLogException
                    hp.t r4 = r12.D
                    jp.a r4 = r4.y1()
                    hp.t r5 = r12.D
                    long r5 = r5.getId()
                    cq.g r7 = r12.E
                    long r7 = r7.getChatId()
                    hp.t r9 = r12.D
                    int r9 = r9.getLastUpdatedAt()
                    java.lang.StringBuilder r10 = new java.lang.StringBuilder
                    r10.<init>()
                    java.lang.String r11 = "Create ChatRoom(Exist) : "
                    r10.append(r11)
                    r10.append(r4)
                    java.lang.String r4 = ", preChatId : "
                    r10.append(r4)
                    r10.append(r5)
                    java.lang.String r4 = ", memoChatId : "
                    r10.append(r4)
                    r10.append(r7)
                    java.lang.String r4 = ", log count : "
                    r10.append(r4)
                    r10.append(r13)
                    java.lang.String r13 = ", lastUpdatedAt : "
                    r10.append(r13)
                    r10.append(r9)
                    java.lang.String r13 = r10.toString()
                    r2.<init>(r13)
                    r13 = 0
                    ry0.InterfaceC1569i.a.a(r1, r2, r13, r3, r13)
                    ry0.J0 r1 = ry0.d0.c()
                    hp.Z$a$r$a r2 = new hp.Z$a$r$a
                    hp.t r4 = r12.D
                    kotlin.jvm.internal.Ref$ObjectRef<hp.t> r5 = r12.F
                    r2.<init>(r4, r5, r13)
                    r12.C = r3
                    java.lang.Object r12 = ry0.i.g(r1, r2, r12)
                    if (r12 != r0) goto La7
                La6:
                    return r0
                La7:
                    kotlin.Unit r12 = kotlin.Unit.a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.C2657r.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$s, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$createChatRoom$10$2", f = "ChatRoomApiHelper.kt", l = {1094}, m = "invokeSuspend")
        public static final class C2658s extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;
            public final /* synthetic */ ChatRoom E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2658s(C2730t c2730t, ChatRoom chatRoom, Continuation<? super C2658s> continuation) {
                super(2, continuation);
                this.D = c2730t;
                this.E = chatRoom;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2658s(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    com.kakao.talk.db.model.chatlog.d dVar = com.kakao.talk.db.model.chatlog.d.a;
                    long id = this.D.getId();
                    this.C = 1;
                    obj = dVar.j0(id, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                int iIntValue = ((Number) obj).intValue();
                InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("Create ChatRoom(Exist) : " + this.D.y1() + ", preChatId : " + this.D.getId() + ", chatId : " + this.E.getChatId() + ", log count : " + iIntValue + ", lastUpdatedAt : " + this.D.getLastUpdatedAt()), null, 2, null);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$t */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"hp/Z$a$t", "LIZ/a0$b;", "", "b", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class t extends a0.b<Unit> {
            public final /* synthetic */ List<C0385a> C;
            public final /* synthetic */ Function0<Unit> D;

            public t(List<C0385a> list, Function0<Unit> function0) {
                this.C = list;
                this.D = function0;
            }

            public void b() throws Exception {
                C2635Z.INSTANCE.y0(this.C);
                Function0<Unit> function0 = this.D;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            public /* bridge */ /* synthetic */ Object call() throws Exception {
                b();
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$u, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$destroyChatRoomsHard$1", f = "ChatRoomApiHelper.kt", l = {1660, 1661}, m = "invokeSuspend")
        public static final class C2659u extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ long D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2659u(long j, Continuation<? super C2659u> continuation) {
                super(2, continuation);
                this.D = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2659u(this.D, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
            
                if (r7.h(r3, r6) == r0) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = rx0.a.f()
                    int r1 = r6.C
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.b(r7)
                    goto L3b
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    kotlin.ResultKt.b(r7)
                    goto L2e
                L1e:
                    kotlin.ResultKt.b(r7)
                    Sg.e r7 = Sg.e.a
                    long r4 = r6.D
                    r6.C = r3
                    java.lang.Object r7 = r7.c(r4, r6)
                    if (r7 != r0) goto L2e
                    goto L3a
                L2e:
                    ch.r r7 = ch.r.a
                    long r3 = r6.D
                    r6.C = r2
                    java.lang.Object r6 = r7.h(r3, r6)
                    if (r6 != r0) goto L3b
                L3a:
                    return r0
                L3b:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.C2659u.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$v */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"hp/Z$a$v", "LIZ/a0$b;", "", "b", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class v extends a0.b<Unit> {
            public final /* synthetic */ List<C0385a> C;

            public v(List<C0385a> list) {
                this.C = list;
            }

            public void b() throws Exception {
                C2635Z.INSTANCE.y0(this.C);
            }

            public /* bridge */ /* synthetic */ Object call() throws Exception {
                b();
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$w, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lcom/kakao/talk/db/model/chatlog/c;", "<anonymous>", "(Lry0/M;)Lcom/kakao/talk/db/model/chatlog/c;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$joinOpenLink$1$1", f = "ChatRoomApiHelper.kt", l = {1166}, m = "invokeSuspend")
        public static final class C2660w extends SuspendLambda implements Function2<ry0.M, Continuation<? super com.kakao.talk.db.model.chatlog.c>, Object> {
            public int C;
            public final /* synthetic */ eq.Response D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2660w(eq.Response response, Continuation<? super C2660w> continuation) {
                super(2, continuation);
                this.D = response;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2660w(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    return obj;
                }
                ResultKt.b(obj);
                IK.i iVar = new IK.i(jq.d.JOINLINK, this.D.a(), false, 4, (DefaultConstructorMarker) null);
                this.C = 1;
                Object objA = F.a.a(iVar, 0L, this, 1, null);
                return objA == objF ? objF : objA;
            }

            public final Object invoke(ry0.M m, Continuation<? super com.kakao.talk.db.model.chatlog.c> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$x */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"hp/Z$a$x", "LIZ/a0$b;", "", "b", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class x extends a0.b<Unit> {
            public final /* synthetic */ C0385a C;

            public x(C0385a c0385a) {
                this.C = c0385a;
            }

            public void b() throws Exception {
                C2635Z.INSTANCE.y0(kotlin.collections.i.listOf(this.C));
            }

            public /* bridge */ /* synthetic */ Object call() throws Exception {
                b();
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$y, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion$leaveChatRoom$3", f = "ChatRoomApiHelper.kt", l = {1822}, m = "invokeSuspend")
        public static final class C2661y extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C2730t D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2661y(C2730t c2730t, Continuation<? super C2661y> continuation) {
                super(2, continuation);
                this.D = c2730t;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2661y(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    Sg.e eVar = Sg.e.a;
                    long id = this.D.getId();
                    this.C = 1;
                    if (eVar.c(id, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: hp.Z$a$z */
        /* JADX INFO: compiled from: ChatRoomApiHelper.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomApiHelper$Companion", f = "ChatRoomApiHelper.kt", l = {855}, m = "processCommonChatOnRoomResponse")
        public static final class z extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public Object F;
            public /* synthetic */ Object G;
            public int I;

            public z(Continuation<? super z> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.G = obj;
                this.I |= Integer.MIN_VALUE;
                return Companion.this.P0(null, null, this);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit A1(Throwable th) {
            C3230H.k();
            return Unit.a;
        }

        public static final Unit C1(Activity activity, long[] jArr, Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            C2635Z.INSTANCE.F1(activity, EnumC2843a.NormalDirect, jArr);
            return Unit.a;
        }

        public static final Unit E1(Activity activity, long[] jArr, Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            C2635Z.INSTANCE.F1(activity, EnumC2843a.NormalMulti, jArr);
            return Unit.a;
        }

        public static final boolean I1(Throwable th) {
            Intrinsics.j(th, "it");
            return true;
        }

        public static final boolean J1(Throwable th) {
            Intrinsics.j(th, "it");
            return false;
        }

        public static final boolean K1(Throwable th) {
            Intrinsics.j(th, "it");
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Future M0(Companion companion, C2730t c2730t, String str, a0.d dVar, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
            boolean z7;
            Companion companion2;
            C2730t c2730t2;
            a0.d dVar2;
            boolean z8;
            boolean z9;
            if ((i & 2) != 0) {
                str = "";
            }
            String str2 = str;
            boolean z10 = (i & 32) != 0 ? false : z4;
            boolean z11 = (i & 64) != 0 ? false : z5;
            if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0) {
                z7 = false;
                companion2 = companion;
                dVar2 = dVar;
                z8 = z2;
                z9 = z3;
                c2730t2 = c2730t;
            } else {
                z7 = z6;
                companion2 = companion;
                c2730t2 = c2730t;
                dVar2 = dVar;
                z8 = z2;
                z9 = z3;
            }
            return companion2.L0(c2730t2, str2, dVar2, z8, z9, z10, z11, z7);
        }

        public static /* synthetic */ Future O0(Companion companion, C2730t c2730t, a0.d dVar, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
            if ((i & 16) != 0) {
                z4 = false;
            }
            if ((i & 32) != 0) {
                z5 = false;
            }
            return companion.N0(c2730t, dVar, z2, z3, z4, z5);
        }

        public static final String Q0() {
            return "caller: C2";
        }

        public static final Unit R(Activity activity, boolean z2, C2730t c2730t, long[] jArr, List list) {
            Intrinsics.j(list, "keys");
            C2635Z.INSTANCE.O(activity, z2, c2730t, jArr, list);
            return Unit.a;
        }

        public static final String R0() {
            return "caller: C7";
        }

        public static final Unit T(Activity activity, boolean z2, C2730t c2730t, long[] jArr, List list) {
            Intrinsics.j(list, "keys");
            C2635Z.INSTANCE.O(activity, z2, c2730t, jArr, list);
            return Unit.a;
        }

        public static final void T0() {
            Tp.a.a.b(new C1946q(10));
        }

        public static final Long U0(Member member) {
            Intrinsics.g(member);
            return Long.valueOf(member.getUserId());
        }

        public static final Long V0(Function1 function1, Object obj) {
            return (Long) function1.invoke(obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void W(Companion companion, long j, List list, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                function0 = null;
            }
            companion.V(j, list, function0);
        }

        public static final boolean X(Throwable th) {
            Intrinsics.j(th, "it");
            return true;
        }

        public static final boolean Y(Throwable th) {
            Intrinsics.j(th, "it");
            return true;
        }

        public static final boolean Y0(Throwable th) {
            Intrinsics.j(th, "it");
            return true;
        }

        public static final boolean Z(Throwable th) {
            Intrinsics.j(th, "it");
            return false;
        }

        public static final boolean Z0(Throwable th) {
            Intrinsics.j(th, "it");
            return true;
        }

        public static final boolean a1(Throwable th) {
            Intrinsics.j(th, "it");
            return true;
        }

        public static /* synthetic */ void b0(Companion companion, C2730t c2730t, boolean z2, boolean z3, Runnable runnable, int i, Object obj) {
            if ((i & 2) != 0) {
                z2 = true;
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            if ((i & 8) != 0) {
                runnable = null;
            }
            companion.a0(c2730t, z2, z3, runnable);
        }

        public static /* synthetic */ void d0(Companion companion, boolean z2, Runnable runnable, int i, Object obj) {
            if ((i & 1) != 0) {
                z2 = true;
            }
            if ((i & 2) != 0) {
                runnable = null;
            }
            companion.c0(z2, runnable);
        }

        public static final boolean d1(C2730t c2730t, Friend friend) {
            if (friend == null || !friend.getType().getIsCompleted()) {
                return true;
            }
            return C2844b.n(c2730t != null ? c2730t.y1() : null) && friend.getAccessPermit() == null;
        }

        public static final void g0(Activity activity, long[] jArr, c.h hVar) {
            c.a aVarB = hVar != null ? hVar.b() : null;
            int i = aVarB == null ? -1 : C2648i.b[aVarB.ordinal()];
            if (i == 1) {
                Intent intent = new Intent();
                intent.putExtra("addedIds", jArr);
                activity.setResult(-1, intent);
                activity.finish();
                return;
            }
            if (i == 2 || i == 3) {
                C3093Z.g(2132019371, 0, null, 0L, 14, null);
                return;
            }
            if (i != 4) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (long j : jArr) {
                List listA = hVar.a();
                if (listA != null && !listA.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            C2635Z.INSTANCE.D1(activity, jArr, arrayList, false);
        }

        public static final void i0(Activity activity, boolean z2, C2730t c2730t, long[] jArr, c.h hVar) {
            c.a aVarB = hVar != null ? hVar.b() : null;
            int i = aVarB == null ? -1 : C2648i.b[aVarB.ordinal()];
            if (i == 1) {
                List listA = hVar.a();
                long[] jArrH = Sz0.c.H(listA != null ? (Long[]) listA.toArray(new Long[0]) : null);
                if (jArrH == null) {
                    jArrH = new long[0];
                }
                C2635Z.INSTANCE.U(activity, z2, c2730t, jArrH);
                return;
            }
            if (i == 2 || i == 3) {
                C3093Z.g(2132019371, 0, null, 0L, 14, null);
                return;
            }
            if (i != 4) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (long j : jArr) {
                List listA2 = hVar.a();
                if (listA2 != null && !listA2.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            C2635Z.INSTANCE.D1(activity, jArr, arrayList, false);
        }

        public static final void k0(long j, Activity activity, long[] jArr, boolean z2, c.h hVar) {
            c.a aVarB = hVar != null ? hVar.b() : null;
            int i = aVarB == null ? -1 : C2648i.b[aVarB.ordinal()];
            if (i == 1) {
                Friend friendP = C.a.p(j);
                if (friendP == null || friendP.M0()) {
                    C2635Z.INSTANCE.F1(activity, EnumC2843a.SecretDirect, jArr);
                    return;
                } else {
                    C2635Z.INSTANCE.x1(activity, friendP);
                    return;
                }
            }
            if (i == 2 || i == 3) {
                C3093Z.g(2132019371, 0, null, 0L, 14, null);
            } else {
                if (i != 4) {
                    return;
                }
                C2635Z.INSTANCE.B1(activity, jArr, z2);
            }
        }

        public static final void m0(Activity activity, long[] jArr, boolean z2, c.h hVar) {
            c.a aVarB = hVar != null ? hVar.b() : null;
            int i = aVarB == null ? -1 : C2648i.b[aVarB.ordinal()];
            if (i == 1) {
                C2635Z.INSTANCE.F1(activity, EnumC2843a.SecretMulti, jArr);
                return;
            }
            if (i == 2 || i == 3) {
                C3093Z.g(2132019371, 0, null, 0L, 14, null);
                return;
            }
            if (i != 4) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (long j : jArr) {
                List listA = hVar.a();
                if (listA != null && !listA.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
            }
            C2635Z.INSTANCE.D1(activity, jArr, arrayList, z2);
        }

        public static final void q0(C2730t c2730t) {
            try {
                C2635Z.INSTANCE.B0(c2730t);
            } catch (SQLException e2) {
                C1560c c1560c = C1560c.a;
                InterfaceC1569i.a.a(c1560c.j(), new NonCrashLogException("retry clearMasterDbOfChatRoom", e2), null, 2, null);
                C2635Z.INSTANCE.B0(c2730t);
                InterfaceC1569i.a.a(c1560c.j(), new NonCrashLogException("retry clearMasterDbOfChatRoom finished"), null, 2, null);
            } finally {
                C2603J0.INSTANCE.j().P(c2730t.getId());
            }
        }

        public static final boolean t1(Throwable th) {
            Intrinsics.j(th, "it");
            C3230H.k();
            return false;
        }

        public static final boolean u1(Throwable th) {
            Intrinsics.j(th, "it");
            C3230H.k();
            return false;
        }

        public static final boolean v1(Throwable th) {
            Intrinsics.j(th, "it");
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List x0(Companion companion, List list, boolean z2, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                function0 = null;
            }
            return companion.w0(list, z2, function0);
        }

        public static final Unit y1(Friend friend, final Activity activity, Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            final long jP = friend.getId();
            if (friend.Y0()) {
                h.a aVar = h.a;
                String referrer = cB.a.CHAT_ETC.getReferrer();
                String profileImageUrl = friend.getProfileImageUrl();
                if (profileImageUrl == null) {
                    profileImageUrl = "";
                }
                h.a.q(aVar, activity, jP, referrer, 2132025333, profileImageUrl, friend.getAccessPermit(), (Long) null, new Runnable() { // from class: hp.N
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2635Z.Companion.z1(activity, jP);
                    }
                }, 64, (Object) null);
            } else {
                i.d(V1.a(), (CoroutineContext) null, (O) null, new C2644P(activity, jP, friend, null), 3, (Object) null).p(new Function1() { // from class: hp.O
                    public final Object invoke(Object obj2) {
                        return C2635Z.Companion.A1((Throwable) obj2);
                    }
                });
            }
            return Unit.a;
        }

        public static final void z1(Activity activity, long j) {
            C2635Z.INSTANCE.F1(activity, EnumC2843a.SecretDirect, new long[]{j});
        }

        public final void A0(C2730t chatRoom) {
            C1736c.a.f(chatRoom.getId());
        }

        public final void B0(C2730t chatRoom) {
            long id = chatRoom.getId();
            C2706m0.a.m(id);
            com.kakao.talk.manager.send.sending.b.a.m(id);
            com.kakao.talk.db.model.chatlog.d.a.X(id);
            if (C2844b.u(chatRoom.y1())) {
                eX.c.a.c(id);
            }
        }

        public final void B1(final Activity activity, final long[] userIds, boolean needToCreateNewChat) {
            b.a aVarD = b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, activity, null, 2, null);
            if (needToCreateNewChat) {
                App.a aVar = App.I;
                aVarD.F(aVar.a().getResources().getString(2132024910));
                String string = aVar.a().getResources().getString(2132017165);
                Intrinsics.i(string, "getString(...)");
                aVarD.T(string, new Function2() { // from class: hp.M
                    public final Object invoke(Object obj, Object obj2) {
                        return C2635Z.Companion.C1(activity, userIds, (Dialog) obj, obj2);
                    }
                });
                b.a.I(aVarD, 2132017158, null, 2, null);
            } else {
                App.a aVar2 = App.I;
                aVarD.F(aVar2.a().getResources().getString(2132024909));
                String string2 = aVar2.a().getResources().getString(2132017165);
                Intrinsics.i(string2, "getString(...)");
                b.a.V(aVarD, string2, null, 2, null);
            }
            aVarD.k0();
        }

        public final void C0(long lastTokenId, long chatRoomId) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(chatRoomId));
            List<C0385a> listZ0 = z0(arrayList, true);
            if (lastTokenId > 0) {
                HU.f.a.A4(lastTokenId);
                C2725r0.a.c(chatRoomId, lastTokenId);
            }
            if (listZ0.isEmpty()) {
                return;
            }
            a0.a.i(new v(listZ0));
        }

        public final List<Long> D0(C2730t chatRoom, List<Long> memberIds) {
            Intrinsics.j(chatRoom, "chatRoom");
            Intrinsics.j(memberIds, "memberIds");
            l lVarU0 = chatRoom.U0();
            ArrayList arrayList = new ArrayList();
            Iterator<Long> it = memberIds.iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                if (!C0989d.a(Kp.b.a).h(jLongValue) && !lVarU0.H(jLongValue)) {
                    if (O3.q(chatRoom)) {
                        arrayList.add(Long.valueOf(jLongValue));
                    } else {
                        Friend friendP = C.a.p(jLongValue);
                        if (friendP == null || !friendP.getType().getIsCompleted() || !friendP.M0()) {
                            arrayList.add(Long.valueOf(jLongValue));
                        }
                    }
                }
            }
            return arrayList;
        }

        public final void D1(final Activity activity, final long[] userIds, List<Long> unavailableIds, boolean proceedToNormalGroupChatWhenUnavaliable) {
            String string;
            String string2;
            ArrayList arrayList = new ArrayList();
            int size = unavailableIds.size() > 5 ? unavailableIds.size() - 5 : 0;
            Iterator<Long> it = unavailableIds.iterator();
            while (it.hasNext()) {
                Friend friendP = C.a.p(it.next().longValue());
                if (friendP != null) {
                    string2 = friendP.b();
                } else {
                    string2 = activity.getString(2132026088);
                    Intrinsics.g(string2);
                }
                arrayList.add(string2);
                if (size > 0) {
                    break;
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            if (proceedToNormalGroupChatWhenUnavaliable) {
                string = size < 1 ? activity.getString(2132024915, strJoinToString$default) : activity.getString(2132024906, strJoinToString$default, Integer.valueOf(unavailableIds.size() - 1));
                Intrinsics.g(string);
            } else {
                string = size < 1 ? activity.getString(2132024914, strJoinToString$default) : activity.getString(2132024905, strJoinToString$default, Integer.valueOf(unavailableIds.size() - 1));
                Intrinsics.g(string);
            }
            b.a aVarD = b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, activity, null, 2, null);
            aVarD.F(string);
            if (proceedToNormalGroupChatWhenUnavaliable) {
                String string3 = App.I.a().getResources().getString(2132017165);
                Intrinsics.i(string3, "getString(...)");
                aVarD.T(string3, new Function2() { // from class: hp.E
                    public final Object invoke(Object obj, Object obj2) {
                        return C2635Z.Companion.E1(activity, userIds, (Dialog) obj, obj2);
                    }
                });
                b.a.I(aVarD, 2132017156, null, 2, null);
            } else {
                String string4 = App.I.a().getString(2132017165);
                Intrinsics.i(string4, "getString(...)");
                b.a.V(aVarD, string4, null, 2, null);
            }
            aVarD.k0();
        }

        public final List<Long> E0(List<Long> localActiveMembers, List<Long> remoteActiveMembers) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : localActiveMembers) {
                if (!remoteActiveMembers.contains(Long.valueOf(((Number) obj).longValue()))) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        public final void F0(C2730t oldChatRoom, List<Integer> metaTypes) throws LocoStatusException {
            C2681f0 c2681f0L3;
            try {
                f<eq.Response> fVarE = i.b(C1298d.b).E(oldChatRoom.getId(), metaTypes);
                if (fVarE != null) {
                    Object value = fVarE.getValue();
                    InterfaceC1314t interfaceC1314tD = f.d(value);
                    if (interfaceC1314tD != null) {
                        if (interfaceC1314tD instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                        }
                        if (!(interfaceC1314tD instanceof LocoStatusError)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                    }
                    eq.Response response = (eq.Response) value;
                    if (response != null) {
                        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(response.getChatId());
                        if (c2730tD0 != null && (c2681f0L3 = c2730tD0.l3(response.b())) != null) {
                            C2681f0.f(c2681f0L3, null, 1, null);
                        }
                        Tp.a.a.b(new C1938i(23, null, 2, null));
                        return;
                    }
                }
                throw new LocoException();
            } catch (Throwable unused) {
            }
        }

        public final void F1(Activity activity, EnumC2843a type, long[] userIds) {
            EnumC2843a enumC2843a;
            String str;
            int i = C2648i.c[type.ordinal()];
            if (i == 1) {
                enumC2843a = EnumC2843a.NormalDirect;
                str = "d";
            } else if (i == 2) {
                enumC2843a = EnumC2843a.NormalMulti;
                str = "m";
            } else if (i == 3) {
                enumC2843a = EnumC2843a.SecretDirect;
                str = "sd";
            } else {
                if (i != 4) {
                    return;
                }
                enumC2843a = EnumC2843a.SecretMulti;
                str = "sm";
            }
            EnumC1925a.C001.action(20).e("t", str).h();
            activity.startActivity(IntentUtils.b.a.g(activity, userIds, Lp.d.NORMAL, enumC2843a));
            if (g00.h.a.b(activity) && (activity instanceof MainActivity)) {
                return;
            }
            activity.finish();
        }

        public final Set<Long> G0(C2730t chatRoom, Ip.a feedType, long userId) {
            HashSet hashSet = new HashSet();
            if (feedType == Ip.a.OPENLINK_KICKED || feedType == Ip.a.CHAT_KICKED) {
                if (!C0989d.a(Kp.b.a).h(userId)) {
                    hashSet.add(Long.valueOf(userId));
                    return hashSet;
                }
                Iterator<Long> it = chatRoom.U0().h().iterator();
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    if (!C0989d.a(Kp.b.a).h(jLongValue)) {
                        hashSet.add(Long.valueOf(jLongValue));
                    }
                }
            } else if (feedType == Ip.a.CHAT_DELETED) {
                Iterator<Long> it2 = chatRoom.U0().h().iterator();
                while (it2.hasNext()) {
                    long jLongValue2 = it2.next().longValue();
                    if (!C0989d.a(Kp.b.a).h(jLongValue2)) {
                        hashSet.add(Long.valueOf(jLongValue2));
                    }
                }
            }
            return hashSet;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007e -> B:23:0x0080). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object G1(java.lang.Iterable<java.lang.Long> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws java.lang.Exception {
            /*
                r10 = this;
                boolean r0 = r12 instanceof ry0.C2635Z.Companion.Q
                if (r0 == 0) goto L13
                r0 = r12
                hp.Z$a$Q r0 = (ry0.C2635Z.Companion.Q) r0
                int r1 = r0.I
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.I = r1
                goto L18
            L13:
                hp.Z$a$Q r0 = new hp.Z$a$Q
                r0.<init>(r12)
            L18:
                java.lang.Object r10 = r0.G
                java.lang.Object r12 = rx0.a.f()
                int r1 = r0.I
                r2 = 1
                if (r1 == 0) goto L3e
                if (r1 != r2) goto L36
                long r3 = r0.F
                long r5 = r0.E
                java.lang.Object r11 = r0.D
                hp.t r11 = (ry0.C2730t) r11
                java.lang.Object r1 = r0.C
                java.util.Iterator r1 = (java.util.Iterator) r1
                kotlin.ResultKt.b(r10)
                r9 = r0
                goto L80
            L36:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L3e:
                kotlin.ResultKt.b(r10)
                java.util.Iterator r10 = r11.iterator()
                r1 = r10
                r9 = r0
            L47:
                boolean r10 = r1.hasNext()
                if (r10 == 0) goto Lb4
                java.lang.Object r10 = r1.next()
                java.lang.Number r10 = (java.lang.Number) r10
                long r10 = r10.longValue()
                hp.J0$a r0 = ry0.C2603J0.INSTANCE
                hp.J0 r0 = r0.j()
                hp.t r4 = r0.d0(r10)
                if (r4 == 0) goto L47
                long r5 = r4.getLastUpdateSeenLogId()
                long r7 = r4.getLastLogId()
                hp.k1$a r3 = ry0.C2697k1.INSTANCE
                r9.C = r1
                r9.D = r4
                r9.E = r5
                r9.F = r7
                r9.I = r2
                java.lang.Object r10 = r3.e(r4, r5, r7, r9)
                if (r10 != r12) goto L7e
                return r12
            L7e:
                r11 = r4
                r3 = r7
            L80:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L89
                goto L47
            L89:
                java.lang.RuntimeException r10 = new java.lang.RuntimeException
                long r11 = r11.getId()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Sync failed: chatRoomId="
                r0.append(r1)
                r0.append(r11)
                java.lang.String r11 = ", curLastUpdateSeen="
                r0.append(r11)
                r0.append(r5)
                java.lang.String r11 = ", latest="
                r0.append(r11)
                r0.append(r3)
                java.lang.String r11 = r0.toString()
                r10.<init>(r11)
                throw r10
            Lb4:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.G1(java.lang.Iterable, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final boolean H0(C2730t chatRoom) {
            return C1147l.c(Kp.b.a).a().d(InterfaceC1137e.b.USER_ACCESS_PERMIT_ENABLED) && C2844b.n(chatRoom.y1());
        }

        @JvmStatic
        public final A0 H1(C2730t chatRoom, Runnable afterJob, Runnable failedCallback) {
            Intrinsics.j(chatRoom, "chatRoom");
            Intrinsics.j(afterJob, "afterJob");
            Intrinsics.j(failedCallback, "failedCallback");
            long lastUpdateSeenLogId = chatRoom.getLastUpdateSeenLogId();
            return i.d(C2635Z.d, C1165d.INSTANCE.g(new Function1() { // from class: hp.W
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.I1((Throwable) obj));
                }
            }, new Function1() { // from class: hp.X
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.J1((Throwable) obj));
                }
            }, new Function1() { // from class: hp.Y
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.K1((Throwable) obj));
                }
            }), (O) null, new C2645R(chatRoom.getLastLogId(), lastUpdateSeenLogId, chatRoom, afterJob, failedCallback, null), 2, (Object) null);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        public final long I0(C2730t preChatRoom) throws LocoStatusException, LocoException {
            List<Integer> listE;
            Object next;
            try {
                eq.Response responseE = q.y().e().e(preChatRoom);
                ChatRoom chatRoom = responseE.getChatRoom();
                C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoom.getChatId());
                OpenLink openLinkD = OpenLink.T.d(responseE.getOpenLink());
                q.B().c(chatRoom.getChatId(), openLinkD);
                if (c2730tD0 == null) {
                    if (!q.y().x(openLinkD) && ((Boolean) C2681f0.f(preChatRoom.g3(chatRoom, EnumC2846d.JOIN_OPENLINK, openLinkD), null, 1, null).get()).booleanValue()) {
                        preChatRoom.U0().f(preChatRoom.getId(), preChatRoom.getLinkId());
                    }
                    c2730tD0 = preChatRoom;
                } else if (((Boolean) C2681f0.f(c2730tD0.i3(chatRoom), null, 1, null).get()).booleanValue()) {
                    c2730tD0.U0().f(chatRoom.getChatId(), c2730tD0.getLinkId());
                }
                if (responseE.getChatLog() != null) {
                    i.f((CoroutineContext) null, new C2660w(responseE, null), 1, (Object) null);
                }
                if (C2844b.l(c2730tD0.y1())) {
                    Boolean pushAlert = chatRoom.getPushAlert();
                    c2730tD0.H3(pushAlert != null ? pushAlert.booleanValue() : true);
                    if (q.s().i(openLinkD, c2730tD0)) {
                        q.s().j(c2730tD0.getLinkId(), c2730tD0.getId(), c2730tD0.n1());
                        Iterator<T> it = c2730tD0.r1().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (((Friend) next).R0()) {
                                break;
                            }
                        }
                        Friend friend = (Friend) next;
                        q.s().d(c2730tD0.getId(), true, friend != null ? Long.valueOf(friend.getId()) : null);
                    }
                }
                c2730tD0.B(jq.d.JOINLINK);
                if (chatRoom.getMetaRevisions() != null && (listE = C2730t.INSTANCE.e(c2730tD0, chatRoom.getMetaRevisions())) != null && !listE.isEmpty()) {
                    C2635Z.INSTANCE.f1(c2730tD0, listE);
                }
                return chatRoom.getChatId();
            } catch (LocoStatusException e2) {
                if (!aL.a.a(e2.c())) {
                    throw e2;
                }
                try {
                    q.y().e().l(preChatRoom, e2.c());
                    throw e2;
                } catch (Throwable unused) {
                    throw e2;
                }
            } catch (Exception e3) {
                throw new LocoException(e3);
            }
        }

        public final void J0(List<Long> chatIds) throws ExecutionException, JSONException, InterruptedException {
            Intrinsics.j(chatIds, "chatIds");
            Iterator<Long> it = chatIds.iterator();
            while (it.hasNext()) {
                C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(it.next().longValue());
                if (c2730tD0 != null && (C2844b.p(c2730tD0.y1()) || c2730tD0.y1() == EnumC2843a.NormalMulti)) {
                    Set<Long> setG0 = C2635Z.INSTANCE.G0(c2730tD0, Ip.a.CHAT_KICKED, C0989d.a(Kp.b.a).getUserId());
                    if (C2844b.p(c2730tD0.y1()) && !setG0.isEmpty()) {
                        C2681f0.f(c2730tD0.p3(setG0).o(true), null, 1, null);
                    }
                    if (c2730tD0.y1() == EnumC2843a.NormalMulti) {
                        C2681f0.f(c2730tD0.O(EnumC2845c.Chat_Kicked), null, 1, null);
                    }
                }
            }
        }

        @JvmStatic
        public final Future<?> K0(C2730t chatRoom, d leaveChatWorker, boolean waiting) {
            Future<?> futureJ;
            Intrinsics.j(leaveChatWorker, "leaveChatWorker");
            if (chatRoom == null) {
                Future<?> futureA = sP.a.a();
                Intrinsics.i(futureA, "dummyFuture(...)");
                return futureA;
            }
            if (!leaveChatWorker.f()) {
                throw new IllegalStateException(("not supported chat room : " + chatRoom).toString());
            }
            if (chatRoom.v2()) {
                C0385a c0385aV0 = v0(chatRoom);
                C2603J0.x1(C2603J0.INSTANCE.j(), false, chatRoom.y1(), 1, null);
                a0.a.i(new x(c0385aV0));
                Future<?> futureA2 = sP.a.a();
                Intrinsics.i(futureA2, "dummyFuture(...)");
                return futureA2;
            }
            com.kakao.talk.wearable.a.a.q(chatRoom.getId());
            i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C2661y(chatRoom, null), 3, (Object) null);
            FK.g<Boolean> gVarB = leaveChatWorker.b();
            if (gVarB != null && (futureJ = gVarB.j(waiting)) != null) {
                return futureJ;
            }
            Future<?> futureA3 = sP.a.a();
            Intrinsics.i(futureA3, "dummyFuture(...)");
            return futureA3;
        }

        @JvmStatic
        public final Future<?> L0(C2730t chatRoom, String reason, a0.d<C2730t> success, boolean waiting, boolean block, boolean report, boolean silence, boolean isBulkExcludeEnabled) {
            Intrinsics.j(chatRoom, "chatRoom");
            Intrinsics.j(reason, "reason");
            return K0(chatRoom, new e(chatRoom, success, block, silence, reason, report, isBulkExcludeEnabled), waiting);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final void L1(C2730t chatRoom, String content) throws Exception {
            Intrinsics.j(content, "content");
            if (chatRoom == null) {
                return;
            }
            try {
                f<eq.Response> fVarV0 = i.b(C1298d.b).v0(chatRoom.getId(), v.a.Notice.getType(), eh.q.a.a(content));
                if (fVarV0 != null) {
                    Object value = fVarV0.getValue();
                    InterfaceC1314t interfaceC1314tD = f.d(value);
                    if (interfaceC1314tD != null) {
                        if (interfaceC1314tD instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                        }
                        if (!(interfaceC1314tD instanceof LocoStatusError)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                    }
                    eq.Response response = (eq.Response) value;
                    if (response != null) {
                        C2681f0.f(chatRoom.k3(ls.v.INSTANCE.a(response.getMeta())), null, 1, null);
                        return;
                    }
                }
                throw new LocoException();
            } catch (Exception e2) {
                InterfaceC1569i.a.a(C1560c.a, new OpenLinkNonCrashException("updateChatNotice\ncontent : " + content, e2), null, 2, null);
                throw e2;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final void M1(C2730t chatRoom, boolean favorite) throws LocoArgumentException, LocoStatusException, LocoException, NoWhenBranchMatchedException {
            C2730t c2730tD0;
            Intrinsics.j(chatRoom, "chatRoom");
            C1298d c1298dB = i.b(C1298d.b);
            long id = chatRoom.getId();
            s.a aVar = s.a.FAVORITE;
            String type = aVar.getType();
            String strD = Sz0.d.d(favorite);
            Intrinsics.i(strD, "toStringTrueFalse(...)");
            f<eq.Response> fVarT0 = c1298dB.t0(id, type, strD);
            if (fVarT0 == null) {
                throw new LocoException();
            }
            InterfaceC1314t interfaceC1314tD = f.d(fVarT0.getValue());
            if (interfaceC1314tD != null) {
                if (interfaceC1314tD instanceof LocoArgumentError) {
                    throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                }
                if (!(interfaceC1314tD instanceof LocoStatusError)) {
                    throw new NoWhenBranchMatchedException();
                }
                throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
            }
            if (O3.q(chatRoom) && (c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoom.getId())) != null) {
                chatRoom = c2730tD0;
            }
            C2681f0.f(chatRoom.e3(aVar, Sz0.d.d(favorite)), null, 1, null);
            HU.f.a.V3(chatRoom.getId(), favorite);
            Tp.a aVar2 = Tp.a.a;
            aVar2.b(new C1942m(2, chatRoom.getId()));
            aVar2.b(new C1946q(2));
            C3093Z.g(favorite ? 2132021126 : 2132021339, 0, null, 0L, 14, null);
        }

        @JvmStatic
        public final Future<?> N0(C2730t chatRoom, a0.d<C2730t> success, boolean waiting, boolean block, boolean silence, boolean isBulkExcludeEnabled) {
            Intrinsics.j(chatRoom, "chatRoom");
            return K0(chatRoom, new C2647h(chatRoom, success, block, silence, isBulkExcludeEnabled), waiting);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void N1(C2730t chatRoom, boolean pinned) throws LocoArgumentException, LocoStatusException, LocoException, NoWhenBranchMatchedException {
            if (chatRoom != null) {
                f<eq.Response> fVarV0 = i.b(C1298d.b).v0(chatRoom.getId(), v.a.Privilege.getType(), "{\"pin_notice\":" + pinned + "}");
                if (fVarV0 != null) {
                    Object value = fVarV0.getValue();
                    InterfaceC1314t interfaceC1314tD = f.d(value);
                    if (interfaceC1314tD != null) {
                        if (interfaceC1314tD instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                        }
                        if (!(interfaceC1314tD instanceof LocoStatusError)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                    }
                    eq.Response response = (eq.Response) value;
                    if (response != null) {
                        C2681f0.f(chatRoom.k3(ls.v.INSTANCE.a(response.getMeta())), null, 1, null);
                        return;
                    }
                }
                throw new LocoException();
            }
        }

        public final void O(Activity activity, boolean fromPicker, C2730t chatRoom, long[] userIds, List<PrivateKeyInfo> privateKeyInfos) {
            ArrayList arrayList = new ArrayList();
            for (long j : userIds) {
                arrayList.add(String.valueOf(j));
            }
            em.t.a().i().getWarehouseModuleUtils().A(chatRoom.getId(), new InviteMembersRequest(arrayList, privateKeyInfos)).j0(new C2649j(activity, fromPicker));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object P(ry0.C2730t r13, long[] r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws com.kakao.talk.loco.exception.LocoArgumentException, java.util.concurrent.ExecutionException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, kotlin.NoWhenBranchMatchedException {
            /*
                Method dump skipped, instruction units count: 317
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.P(hp.t, long[], kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX WARN: Removed duplicated region for block: B:104:0x02af  */
        /* JADX WARN: Removed duplicated region for block: B:107:0x02c0  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x017e  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x018b  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x01ba  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01ff  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0217  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0222  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0237  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0267  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object P0(ry0.C2730t r11, eq.Response r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.util.concurrent.ExecutionException, org.json.JSONException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, java.lang.InterruptedException {
            /*
                Method dump skipped, instruction units count: 718
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.P0(hp.t, eq.y, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void Q(final Activity activity, final C2730t chatRoom, final long[] userIds) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(chatRoom, "chatRoom");
            Intrinsics.j(userIds, "userIds");
            final boolean z2 = false;
            if (C2844b.u(chatRoom.y1())) {
                h0(activity, false, chatRoom, userIds);
                return;
            }
            if (!chatRoom.H2()) {
                U(activity, false, chatRoom, userIds);
                return;
            }
            com.kakao.talk.activity.d dVarG = com.kakao.talk.activity.b.d.a().g();
            if ((dVarG instanceof com.kakao.talk.activity.d ? dVarG : null) != null) {
                em.t.a().i().getWarehouseModuleUtils().u(chatRoom.getId(), userIds, new Function1() { // from class: hp.P
                    public final Object invoke(Object obj) {
                        return C2635Z.Companion.R(activity, z2, chatRoom, userIds, (List) obj);
                    }
                });
            }
        }

        public final void S(final Activity activity, final C2730t chatRoom, final long[] userIds) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(chatRoom, "chatRoom");
            Intrinsics.j(userIds, "userIds");
            final boolean z2 = true;
            if (C2844b.u(chatRoom.y1())) {
                h0(activity, true, chatRoom, userIds);
            } else if (!chatRoom.H2()) {
                U(activity, true, chatRoom, userIds);
            } else {
                em.t.a().i().getWarehouseModuleUtils().u(chatRoom.getId(), userIds, new Function1() { // from class: hp.z
                    public final Object invoke(Object obj) {
                        return C2635Z.Companion.T(activity, z2, chatRoom, userIds, (List) obj);
                    }
                });
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x018f  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0189 A[EDGE_INSN: B:62:0x0189->B:54:0x0189 BREAK  A[LOOP:0: B:44:0x014f->B:65:0x014f], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object S0(eq.Response r19, kotlin.coroutines.Continuation<? super java.lang.Boolean> r20) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 417
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.S0(eq.g1, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void U(Activity activity, boolean fromPicker, C2730t chatRoom, long[] userIds) {
            try {
                i.d(C2635Z.d, C1165d.INSTANCE.f(), (O) null, new C2651l(chatRoom, userIds, fromPicker, activity, null), 2, (Object) null);
            } catch (Exception unused) {
            }
        }

        @JvmStatic
        public final void V(long chatRoomId, List<Long> members, Function0<String> extraInfo) {
            Intrinsics.j(members, "members");
            if (members.isEmpty()) {
                return;
            }
            i.d(C2635Z.e, C1165d.INSTANCE.g(new Function1() { // from class: hp.T
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.X((Throwable) obj));
                }
            }, new Function1() { // from class: hp.U
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.Y((Throwable) obj));
                }
            }, new Function1() { // from class: hp.V
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.Z((Throwable) obj));
                }
            }), (O) null, new C2652m(members, chatRoomId, extraInfo, null), 2, (Object) null);
        }

        public final void W0(C2730t chatRoom, eq.Response response) {
            if (response.getPlusChatStatus() == null || chatRoom.U0().h().size() <= 0 || !HU.f.a.G2(response.getPlusChatStatusRevision())) {
                i.d(V1.a(), (CoroutineContext) null, (O) null, new M(chatRoom, null), 3, (Object) null);
            } else {
                Friend friendM = chatRoom.U0().m();
                Intrinsics.g(friendM);
                H1.a.M(friendM.getId(), chatRoom.getId(), response.getPlusChatStatusRevision(), response.getPlusChatStatus());
            }
            i.d(V1.a(), (CoroutineContext) null, (O) null, new C2636C(chatRoom, null), 3, (Object) null);
        }

        public final void X0(long chatId, int type, long linkId) {
            if (Intrinsics.e(C1298d.b.L().getValue(), g.a.a)) {
                i.d(C2635Z.d, C1165d.INSTANCE.g(new Function1() { // from class: hp.G
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2635Z.Companion.Y0((Throwable) obj));
                    }
                }, new Function1() { // from class: hp.H
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2635Z.Companion.Z0((Throwable) obj));
                    }
                }, new Function1() { // from class: hp.I
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2635Z.Companion.a1((Throwable) obj));
                    }
                }), (O) null, new C2637D(chatId, type, linkId, null), 2, (Object) null);
            }
        }

        @JvmStatic
        public final void a0(C2730t chatRoom, boolean showResultToast, boolean hideWaitingDialog, Runnable afterJob) {
            Intrinsics.j(chatRoom, "chatRoom");
            C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoom.getId());
            if (c2730tD0 != null) {
                boolean z2 = !c2730tD0.s0().W();
                if (!c2730tD0.v2()) {
                    i.d(C2635Z.d, C1165d.INSTANCE.f(), (O) null, new C2653n(c2730tD0, z2, showResultToast, afterJob, hideWaitingDialog, null), 2, (Object) null);
                    return;
                }
                c2730tD0.q3(z2);
                Tp.a.a.b(new C1938i(3, null, 2, null));
                if (hideWaitingDialog) {
                    C3230H.n();
                }
            }
        }

        @JvmStatic
        public final Object b1(long j, Continuation<? super Unit> continuation) throws LocoArgumentException, ExecutionException, LocoException, LocoStatusException, InterruptedException {
            Object objG = i.g(d0.b(), new C2638E(j, null), continuation);
            return objG == rx0.a.f() ? objG : Unit.a;
        }

        @JvmStatic
        public final void c0(boolean showResultToast, Runnable afterJob) {
            i.d(C2635Z.d, C1165d.INSTANCE.f(), (O) null, new C2654o(showResultToast, afterJob, null), 2, (Object) null);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0212, code lost:
        
            if (r2.b(r11, r5, r3) == r4) goto L90;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01f7  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object c1(long r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) throws com.kakao.talk.loco.exception.LocoArgumentException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, org.json.JSONException, kotlin.NoWhenBranchMatchedException {
            /*
                Method dump skipped, instruction units count: 590
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.c1(long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final void e0(long chatId) throws LocoArgumentException, LocoException, LocoStatusException, NoWhenBranchMatchedException {
            if (chatId > 0) {
                f<C2030w> fVarS = i.b(C1298d.b).s(chatId);
                if (fVarS == null) {
                    throw new LocoException();
                }
                InterfaceC1314t interfaceC1314tD = f.d(fVarS.getValue());
                if (interfaceC1314tD == null) {
                    i.d(V1.a(), (CoroutineContext) null, (O) null, new C2655p(chatId, null), 3, (Object) null);
                } else {
                    if (interfaceC1314tD instanceof LocoArgumentError) {
                        throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                    }
                    if (!(interfaceC1314tD instanceof LocoStatusError)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }

        public final void e1(C2730t chatRoom) {
            Intrinsics.j(chatRoom, "chatRoom");
            i.d(C2635Z.d, C1165d.INSTANCE.f(), (O) null, new C2639G(chatRoom, null), 2, (Object) null);
        }

        public final void f0(final Activity activity, final long[] userIds) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(userIds, "userIds");
            com.kakao.talk.secret.c.a.g(userIds, new a0.d() { // from class: hp.S
                public final void onResult(Object obj) {
                    C2635Z.Companion.g0(activity, userIds, (c.h) obj);
                }
            }, true);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        public final void f1(C2730t oldChatRoom, List<Integer> metaTypes) throws LocoStatusException {
            try {
                f<eq.Response> fVarF = i.b(C1298d.b).F(oldChatRoom.getId(), metaTypes);
                if (fVarF != null) {
                    Object value = fVarF.getValue();
                    InterfaceC1314t interfaceC1314tD = f.d(value);
                    if (interfaceC1314tD != null) {
                        if (interfaceC1314tD instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                        }
                        if (!(interfaceC1314tD instanceof LocoStatusError)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                    }
                    eq.Response response = (eq.Response) value;
                    if (response != null) {
                        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(response.getChatId());
                        if (c2730tD0 != null) {
                            C2681f0.f(c2730tD0.c3(response.b()), null, 1, null);
                        }
                        Tp.a.a.b(new C1938i(38, null, 2, null));
                        return;
                    }
                }
                throw new LocoException();
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
        
            if (i1(r13, r9) == r0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
        
            if (h1(r13, r9) == r0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c1, code lost:
        
            if (r14.P0(r13, (eq.Response) r12, r9) == r0) goto L47;
         */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object g1(ry0.C2730t r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) throws com.kakao.talk.loco.exception.LocoArgumentException, java.util.concurrent.ExecutionException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, org.json.JSONException, kotlin.NoWhenBranchMatchedException, java.lang.InterruptedException, com.kakao.talk.secret.SecretChatException.LocoSecretChatException {
            /*
                Method dump skipped, instruction units count: 244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.g1(hp.t, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void h0(final Activity activity, final boolean fromPicker, final C2730t chatRoom, final long[] userIds) {
            com.kakao.talk.secret.c.a.g(userIds, new a0.d() { // from class: hp.K
                public final void onResult(Object obj) {
                    C2635Z.Companion.i0(activity, fromPicker, chatRoom, userIds, (c.h) obj);
                }
            }, C2844b.l(chatRoom.y1()));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object h1(ry0.C2730t r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.util.concurrent.ExecutionException, com.kakao.talk.loco.exception.LocoArgumentException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, org.json.JSONException, kotlin.NoWhenBranchMatchedException, java.lang.InterruptedException {
            /*
                Method dump skipped, instruction units count: 361
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.h1(hp.t, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00d0 A[Catch: LocoInsecureSecretChatError -> 0x0053, TryCatch #1 {LocoInsecureSecretChatError -> 0x0053, blocks: (B:38:0x00ca, B:40:0x00d0, B:42:0x00d4, B:43:0x00dc, B:45:0x00e0, B:54:0x011b, B:55:0x0123, B:51:0x00f7, B:52:0x0104, B:53:0x0110, B:56:0x0124, B:57:0x0129, B:21:0x004f, B:29:0x008c, B:31:0x0090, B:33:0x009a, B:58:0x012a, B:59:0x012f, B:26:0x005c), top: B:68:0x0024 }] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object i1(ry0.C2730t r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.util.concurrent.ExecutionException, com.kakao.talk.loco.exception.LocoArgumentException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, org.json.JSONException, kotlin.NoWhenBranchMatchedException, java.lang.InterruptedException, com.kakao.talk.secret.SecretChatException.LocoSecretChatException {
            /*
                Method dump skipped, instruction units count: 334
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.i1(hp.t, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void j0(final Activity activity, final long userId, final boolean needToCreateNewChat) {
            Intrinsics.j(activity, "activity");
            final long[] jArr = {userId};
            Intent intentG = IntentUtils.b.a.g(activity, jArr, Lp.d.NORMAL, EnumC2843a.SecretDirect);
            a0.d dVar = new a0.d() { // from class: hp.A
                public final void onResult(Object obj) {
                    C2635Z.Companion.k0(userId, activity, jArr, needToCreateNewChat, (c.h) obj);
                }
            };
            C2730t c2730tD1 = C2603J0.INSTANCE.j().d1(jArr[0]);
            Friend friendP = C.a.p(userId);
            if (c2730tD1 == null || c2730tD1.v2() || friendP == null || !friendP.M0()) {
                com.kakao.talk.secret.c.a.g(jArr, dVar, false);
                return;
            }
            activity.startActivity(intentG);
            if (g00.h.a.b(activity) && (activity instanceof MainActivity)) {
                return;
            }
            activity.finish();
        }

        public final void j1(long chatId, long logId) {
            new K(chatId, logId).j(true);
        }

        public final Object k1(C2730t c2730t, Continuation<? super List<Long>> continuation) throws LocoArgumentException, LocoStatusException, LocoException {
            return i.g(d0.b(), new C2640L(c2730t, null), continuation);
        }

        public final void l0(final Activity activity, final long[] userIds, final boolean proceedToNormalGroupChatWhenUnavaliable) {
            Intrinsics.j(activity, "activity");
            Intrinsics.j(userIds, "userIds");
            com.kakao.talk.secret.c.a.g(userIds, new a0.d() { // from class: hp.y
                public final void onResult(Object obj) {
                    C2635Z.Companion.m0(activity, userIds, proceedToNormalGroupChatWhenUnavaliable, (c.h) obj);
                }
            }, true);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00da, code lost:
        
            if (r13 == r1) goto L42;
         */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00ba A[Catch: all -> 0x003f, TryCatch #1 {all -> 0x003f, blocks: (B:13:0x003a, B:43:0x00dd, B:64:0x012c, B:34:0x00b6, B:36:0x00ba, B:38:0x00c4, B:40:0x00c8, B:47:0x00f8, B:49:0x00fc, B:51:0x0100, B:55:0x0117, B:52:0x0109, B:53:0x010e, B:54:0x010f, B:56:0x0118, B:57:0x011d, B:20:0x005c), top: B:72:0x0022 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x012a A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00da -> B:43:0x00dd). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object l1(long r10, java.util.List<java.lang.Long> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 346
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.l1(long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final Object m1(com.kakao.talk.db.model.chatlog.c cVar, String str, JSONObject jSONObject, String str2, Continuation<? super Boolean> continuation) throws Exception {
            return i.b(C2635Z.d, (CoroutineContext) null, (O) null, new C2642N(cVar, str, jSONObject, str2, null), 3, (Object) null).d(continuation);
        }

        public final void n0(C2730t chatRoom, ls.w sharedMetaRevision) {
            if (sharedMetaRevision != null) {
                v.a aVar = v.a.OpenLinkBotCommand;
                if (sharedMetaRevision.c(aVar)) {
                    if (q.s().i(q.y().c(chatRoom.getLinkId()), chatRoom)) {
                        long jB = sharedMetaRevision.b(aVar);
                        long jO = q.s().o(chatRoom.getLinkId());
                        if (jO == 0 || jO < jB) {
                            q.s().j(chatRoom.getLinkId(), chatRoom.getId(), jB);
                        }
                    }
                }
            }
        }

        public final String n1(long chatRoomId, int size, String suffix, String orgImagePath) throws Throwable {
            BufferedOutputStream bufferedOutputStream;
            File fileT = n.t("file://" + (C1064B.a.p() + "/" + chatRoomId) + orgImagePath + suffix, "default", n.a.m().getValue());
            Bitmap bitmapV = Intrinsics.e(suffix, "lg") ? ImageUtils.v(orgImagePath, size, size) : ImageUtils.i(orgImagePath, size, size);
            BufferedOutputStream bufferedOutputStream2 = null;
            absolutePath = null;
            String absolutePath = null;
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileT));
                try {
                    bitmapV.compress(ImageUtils.a, 90, bufferedOutputStream);
                    absolutePath = fileT.getAbsolutePath();
                } catch (Exception unused) {
                    if (bufferedOutputStream != null) {
                    }
                    return absolutePath;
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream2 = bufferedOutputStream;
                    if (bufferedOutputStream2 != null) {
                        try {
                            bufferedOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                bufferedOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException unused4) {
            }
            return absolutePath;
        }

        public final void o0(C2730t chatRoom) {
            long id = chatRoom.getId();
            D.f().n(id);
            L00.c.f.d(id);
            n.M(String.valueOf(id));
            n.a.L(String.valueOf(id));
            ch.c.a.d(id);
            HU.f.a.s3(id);
        }

        public final Pair<String, String> o1(long chatRoomId, String orgImagePath) {
            Intrinsics.j(orgImagePath, "orgImagePath");
            return new Pair<>(n1(chatRoomId, 1280, "lg", orgImagePath), n1(chatRoomId, 110, "sm", orgImagePath));
        }

        public final void p0(final C2730t chatRoom) {
            MasterDatabase.INSTANCE.c().J(new Runnable() { // from class: hp.Q
                @Override // java.lang.Runnable
                public final void run() {
                    C2635Z.Companion.q0(chatRoom);
                }
            });
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void p1(long chatId, Kl.a category, boolean isPushAlertEnabled) throws LocoArgumentException, ExecutionException, LocoStatusException, LocoException, NoWhenBranchMatchedException, InterruptedException {
            Intrinsics.j(category, "category");
            C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatId);
            if (c2730tD0 == null) {
                return;
            }
            s.a aVar = s.a.CHAT_CATEGORY;
            String type = aVar.getType();
            C1298d c1298d = C1298d.b;
            f<eq.Response> fVarT0 = i.b(c1298d).t0(chatId, type, category.getValue());
            if (fVarT0 == null) {
                throw new LocoException();
            }
            Object value = fVarT0.getValue();
            InterfaceC1314t interfaceC1314tD = f.d(value);
            if (interfaceC1314tD != null) {
                if (interfaceC1314tD instanceof LocoArgumentError) {
                    throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                }
                if (!(interfaceC1314tD instanceof LocoStatusError)) {
                    throw new NoWhenBranchMatchedException();
                }
                throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
            }
            eq.Response response = (eq.Response) value;
            if (Intrinsics.e(response.getType(), type)) {
                if (category == Kl.a.DEFAULT) {
                    f<eq.Response> fVarI0 = i.b(c1298d).I0(c2730tD0.getId(), Boolean.TRUE, null);
                    if (fVarI0 == null) {
                        throw new LocoException();
                    }
                    InterfaceC1314t interfaceC1314tD2 = f.d(fVarI0.getValue());
                    if (interfaceC1314tD2 != null) {
                        if (interfaceC1314tD2 instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD2);
                        }
                        if (!(interfaceC1314tD2 instanceof LocoStatusError)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD2);
                    }
                    c2730tD0.q3(isPushAlertEnabled);
                } else {
                    f<eq.Response> fVarI02 = i.b(c1298d).I0(c2730tD0.getId(), Boolean.FALSE, null);
                    if (fVarI02 == null) {
                        throw new LocoException();
                    }
                    InterfaceC1314t interfaceC1314tD3 = f.d(fVarI02.getValue());
                    if (interfaceC1314tD3 != null) {
                        if (interfaceC1314tD3 instanceof LocoArgumentError) {
                            throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD3);
                        }
                        if (!(interfaceC1314tD3 instanceof LocoStatusError)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD3);
                    }
                    c2730tD0.q3(isPushAlertEnabled);
                }
                C2681f0.f(c2730tD0.e3(aVar, response.getContent()).q().o(false), null, 1, null).get();
                TP.c.a.d(chatId);
            }
        }

        public final void q1(boolean isAdOn) {
            Tp.a.a.b(new C1938i(94, Boolean.valueOf(isAdOn)));
        }

        public final void r0(C2730t chatRoom, eq.Response response) {
            List<Long> listE0 = E0(chatRoom.U0().h(), response.a());
            if (listE0.isEmpty()) {
                return;
            }
            B1.a.c(CollectionsKt.toSet(listE0), chatRoom.getLinkId());
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            if (((eq.Response) r4) != null) goto L26;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void r1(long r4, java.lang.String r6) throws com.kakao.talk.loco.exception.LocoArgumentException, com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, kotlin.NoWhenBranchMatchedException {
            /*
                r3 = this;
                java.lang.String r3 = "pushSound"
                kotlin.jvm.internal.Intrinsics.j(r6, r3)
                hp.J0$a r3 = ry0.C2603J0.INSTANCE
                hp.J0 r3 = r3.j()
                hp.t r3 = r3.d0(r4)
                r0 = 0
                if (r3 == 0) goto L75
                jp.a r1 = r3.y1()
                boolean r1 = jp.C2844b.u(r1)
                if (r1 != 0) goto L6b
                IZ.W1 r1 = IZ.W1.a
                boolean r1 = r1.a()
                if (r1 != 0) goto L6b
                Xp.d r1 = ry0.C1298d.b
                Xp.d r1 = FK.i.b(r1)
                ls.s$a r2 = ls.s.a.PUSHSOUND
                java.lang.String r2 = r2.getType()
                com.kakao.talk.core.loco.f r4 = r1.t0(r4, r2, r6)
                if (r4 == 0) goto L65
                java.lang.Object r4 = r4.getValue()
                Xp.t r5 = com.kakao.talk.core.loco.f.d(r4)
                if (r5 != 0) goto L45
                eq.U1 r4 = (eq.Response) r4
                if (r4 == 0) goto L65
                goto L6b
            L45:
                boolean r3 = r5 instanceof ry0.LocoArgumentError
                if (r3 != 0) goto L5c
                boolean r3 = r5 instanceof ry0.LocoStatusError
                if (r3 == 0) goto L56
                com.kakao.talk.loco.exception.LocoStatusException$a r3 = com.kakao.talk.loco.exception.LocoStatusException.G
                Xp.E r5 = (ry0.LocoStatusError) r5
                com.kakao.talk.loco.exception.LocoStatusException r3 = r3.a(r5)
                goto L64
            L56:
                kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
                r3.<init>()
                throw r3
            L5c:
                com.kakao.talk.loco.exception.LocoArgumentException$a r3 = com.kakao.talk.loco.exception.LocoArgumentException.C
                Xp.e r5 = (ry0.LocoArgumentError) r5
                com.kakao.talk.loco.exception.LocoArgumentException r3 = r3.a(r5)
            L64:
                throw r3
            L65:
                com.kakao.talk.loco.net.exception.LocoException r3 = new com.kakao.talk.loco.net.exception.LocoException
                r3.<init>()
                throw r3
            L6b:
                ls.s$a r4 = ls.s.a.PUSHSOUND
                hp.f0 r3 = r3.e3(r4, r6)
                r4 = 1
                ry0.C2681f0.f(r3, r0, r4, r0)
            L75:
                Tp.a r3 = Tp.a.a
                eA.i r4 = new eA.i
                r5 = 3
                r6 = 2
                r4.<init>(r5, r0, r6, r0)
                r3.b(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2635Z.Companion.r1(long, java.lang.String):void");
        }

        public final void s0(long chatRoomId, boolean isOpenChat, List<? extends Friend> updateFriends, List<Long> removeFriendIds, long linkId) {
            i.d(N.a(C1148a.a()), (CoroutineContext) null, (O) null, new C2656q(isOpenChat, removeFriendIds, chatRoomId, linkId, updateFriends, null), 3, (Object) null);
        }

        @JvmStatic
        public final void s1(C2730t chatRoom, boolean hide, boolean showWaitingDialog) {
            Intrinsics.j(chatRoom, "chatRoom");
            i.d(C2635Z.d, C1165d.INSTANCE.g(new Function1() { // from class: hp.B
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.t1((Throwable) obj));
                }
            }, new Function1() { // from class: hp.C
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.u1((Throwable) obj));
                }
            }, new Function1() { // from class: hp.D
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C2635Z.Companion.v1((Throwable) obj));
                }
            }), (O) null, new C2643O(chatRoom, hide, showWaitingDialog, null), 2, (Object) null);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final long t0(C2730t preChatRoom) throws Exception {
            ChatRoom chatRoom;
            ChatRoom chatRoom2;
            eq.Response response;
            Intrinsics.j(preChatRoom, "preChatRoom");
            if (C2844b.p(preChatRoom.y1())) {
                return I0(preChatRoom);
            }
            List<Long> listH = preChatRoom.U0().h();
            try {
                if (C2844b.u(preChatRoom.y1())) {
                    eq.Response responseO = com.kakao.talk.secret.c.a.O(listH);
                    response = responseO;
                    chatRoom2 = responseO.getChatRoom();
                } else {
                    if (C2844b.s(preChatRoom.y1())) {
                        f fVarB = InterfaceC1313s.a.b(i.b(C1298d.b), listH, null, 2, null);
                        if (fVarB == null) {
                            throw new LocoException();
                        }
                        Object value = fVarB.getValue();
                        InterfaceC1314t interfaceC1314tD = f.d(value);
                        if (interfaceC1314tD != null) {
                            if (interfaceC1314tD instanceof LocoArgumentError) {
                                throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                            }
                            if (interfaceC1314tD instanceof LocoStatusError) {
                                throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        chatRoom = ((eq.Response) value).getChatRoom();
                    } else if (C2844b.k(preChatRoom.y1())) {
                        f fVarA = InterfaceC1313s.a.a(i.b(C1298d.b), CollectionsKt.emptyList(), null, null, Boolean.TRUE, 6, null);
                        if (fVarA == null) {
                            throw new LocoException();
                        }
                        Object value2 = fVarA.getValue();
                        InterfaceC1314t interfaceC1314tD2 = f.d(value2);
                        if (interfaceC1314tD2 != null) {
                            if (interfaceC1314tD2 instanceof LocoArgumentError) {
                                throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD2);
                            }
                            if (interfaceC1314tD2 instanceof LocoStatusError) {
                                throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD2);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        chatRoom = ((eq.Response) value2).getChatRoom();
                    } else if (C2844b.r(preChatRoom.y1())) {
                        String clientIdForPartnerChat = preChatRoom.getClientIdForPartnerChat();
                        if (clientIdForPartnerChat == null) {
                            throw new IllegalStateException("clientId is null");
                        }
                        f<eq.Response> fVarF = i.b(C1298d.b).f(kotlin.collections.i.listOf(CollectionsKt.first(listH)), clientIdForPartnerChat);
                        if (fVarF == null) {
                            throw new LocoException();
                        }
                        Object value3 = fVarF.getValue();
                        InterfaceC1314t interfaceC1314tD3 = f.d(value3);
                        if (interfaceC1314tD3 != null) {
                            if (interfaceC1314tD3 instanceof LocoArgumentError) {
                                throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD3);
                            }
                            if (interfaceC1314tD3 instanceof LocoStatusError) {
                                throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD3);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        chatRoom = ((eq.Response) value3).getChatRoom();
                    } else {
                        f fVarA2 = InterfaceC1313s.a.a(i.b(C1298d.b), listH, preChatRoom.getPreChatroomTitle(), preChatRoom.getPreChatroomUploadImageUrl(), null, 8, null);
                        if (fVarA2 == null) {
                            throw new LocoException();
                        }
                        Object value4 = fVarA2.getValue();
                        InterfaceC1314t interfaceC1314tD4 = f.d(value4);
                        if (interfaceC1314tD4 != null) {
                            if (interfaceC1314tD4 instanceof LocoArgumentError) {
                                throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD4);
                            }
                            if (interfaceC1314tD4 instanceof LocoStatusError) {
                                throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD4);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        chatRoom = ((eq.Response) value4).getChatRoom();
                    }
                    chatRoom2 = chatRoom;
                    response = null;
                }
                if (chatRoom2 == null) {
                    return 0L;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoom2.getChatId());
                objectRef.C = c2730tD0;
                if (c2730tD0 == null) {
                    if (((Boolean) C2681f0.f(C2730t.h3(preChatRoom, chatRoom2, EnumC2846d.CREATE, null, 4, null), null, 1, null).get()).booleanValue()) {
                        preChatRoom.U0().e(preChatRoom.getId());
                    }
                    objectRef.C = preChatRoom;
                } else {
                    if (c2730tD0.y1() == EnumC2843a.Memo) {
                        i.d(N.a(d0.b().plus(V0.b((A0) null, 1, (Object) null))), (CoroutineContext) null, (O) null, new C2657r(preChatRoom, chatRoom2, objectRef, null), 3, (Object) null);
                    } else {
                        i.d(N.a(d0.b().plus(V0.b((A0) null, 1, (Object) null))), (CoroutineContext) null, (O) null, new C2658s(preChatRoom, chatRoom2, null), 3, (Object) null);
                    }
                    preChatRoom.getId();
                    Objects.toString(preChatRoom.y1());
                    C2730t c2730t = (C2730t) objectRef.C;
                    Intrinsics.g(chatRoom2);
                    if (((Boolean) C2681f0.f(c2730t.i3(chatRoom2), null, 1, null).get()).booleanValue()) {
                        ((C2730t) objectRef.C).U0().e(((C2730t) objectRef.C).getId());
                    }
                }
                if (C2844b.l(((C2730t) objectRef.C).y1())) {
                    ((C2730t) objectRef.C).H3(true);
                }
                if (C2844b.u(((C2730t) objectRef.C).y1())) {
                    try {
                        com.kakao.talk.secret.c.a.C((C2730t) objectRef.C, response);
                    } catch (SecretChatException.LocoInsecureSecretChatError e2) {
                        if (HU.f.a.s2()) {
                            InterfaceC1569i.a.a(C1560c.a.j(), e2, null, 2, null);
                        }
                        C2635Z.INSTANCE.u0(e2.c(), EnumC2845c.InsecureSecretChatError);
                        throw new Exception((Throwable) e2);
                    }
                }
                return chatRoom2.getChatId();
            } catch (Exception e3) {
                throw new LocoException(e3);
            } catch (LocoStatusException e4) {
                throw e4;
            }
        }

        @JvmStatic
        public final void u0(long chatRoomId, EnumC2845c deactivationType) {
            C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(chatRoomId);
            if (c2730tD0 == null || !C2844b.u(c2730tD0.y1())) {
                return;
            }
            Intrinsics.g(deactivationType);
            C2681f0.f(c2730tD0.O(deactivationType), null, 1, null);
        }

        public final C0385a v0(C2730t chatRoom) {
            long id = chatRoom.getId();
            chatRoom.x4(true);
            C2603J0.INSTANCE.j().o1(id);
            com.kakao.talk.manager.send.sending.b.a.q(id);
            B.x0().g1(id);
            HU.f.a.s3(id);
            if (C2844b.u(chatRoom.y1())) {
                com.kakao.talk.secret.c.a.H(chatRoom.getId(), chatRoom.getLastSKeyToken());
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (O3.q(chatRoom)) {
                arrayList2.addAll(chatRoom.U0().u());
            } else {
                Iterator<Long> it = chatRoom.U0().u().iterator();
                while (it.hasNext()) {
                    Friend friendP = C.a.p(it.next().longValue());
                    if (friendP != null) {
                        friendP.g1(id);
                        arrayList.add(friendP);
                    }
                }
            }
            if (!O3.r(chatRoom) && C2844b.p(chatRoom.y1())) {
                q.y().p(chatRoom);
            }
            TP.c.a.c(id);
            return new C0385a(chatRoom, arrayList, arrayList2);
        }

        @JvmStatic
        public final List<Long> w0(List<Long> chatRoomIds, boolean forceLeave, Function0<Unit> afterJob) {
            Intrinsics.j(chatRoomIds, "chatRoomIds");
            List<C0385a> listZ0 = z0(chatRoomIds, forceLeave);
            if (!listZ0.isEmpty()) {
                a0.a.i(new t(listZ0, afterJob));
            }
            List<C0385a> list = listZ0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((C0385a) it.next()).getChatRoom().getId()));
            }
            return arrayList;
        }

        public final void w1(C2730t chatRoom) {
            ls.q qVarD;
            try {
                OpenLink openLinkC = q.y().c(chatRoom.getLinkId());
                if (!C2844b.p(chatRoom.y1()) || openLinkC == null || (qVarD = q.D().d(openLinkC, chatRoom)) == null) {
                    return;
                }
                C2681f0.f(chatRoom.k3(qVarD), null, 1, null);
                Tp.a.a.b(new C1938i(23, null, 2, null));
            } catch (Throwable unused) {
            }
        }

        public final void x1(final Activity activity, final Friend member) {
            b.a aVarD = b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, activity, null, 2, null);
            aVarD.F(activity.getString(2132024901, member.b()));
            String string = App.I.a().getString(2132017165);
            Intrinsics.i(string, "getString(...)");
            aVarD.T(string, new Function2() { // from class: hp.J
                public final Object invoke(Object obj, Object obj2) {
                    return C2635Z.Companion.y1(member, activity, (Dialog) obj, obj2);
                }
            });
            b.a.I(aVarD, 2132017156, null, 2, null);
            aVarD.k0();
        }

        public final void y0(List<C0385a> list) {
            if (list.isEmpty()) {
                return;
            }
            for (C0385a c0385a : list) {
                C2730t chatRoom = c0385a.getChatRoom();
                long id = chatRoom.getId();
                try {
                    p0(chatRoom);
                    o0(chatRoom);
                    s0(id, O3.q(chatRoom), c0385a.c(), c0385a.b(), chatRoom.getLinkId());
                    A0(chatRoom);
                    em.t.a().i().getWarehouseInfo().i();
                    aw.b.INSTANCE.d(b.Companion.AbstractC0212a.C0213a.a);
                    i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new C2659u(id, null), 3, (Object) null);
                } catch (Throwable th) {
                    InterfaceC1569i.a.a(C1560c.a, new DeleteChatRoomHardException(id, th), null, 2, null);
                    Unit unit = Unit.a;
                }
            }
        }

        public final List<C0385a> z0(List<Long> chatRoomIds, boolean isLeftChatRoom) {
            if (chatRoomIds.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Long> it = chatRoomIds.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                C2730t c2730tH0 = C2603J0.INSTANCE.j().h0(jLongValue);
                if (c2730tH0 != null) {
                    if (isLeftChatRoom || !C2844b.u(c2730tH0.y1())) {
                        if (c2730tH0.d2()) {
                            z2 = true;
                        }
                        arrayList.add(v0(c2730tH0));
                    } else {
                        u0(jLongValue, EnumC2845c.ChatNotFound);
                    }
                }
            }
            C2603J0.i1(C2603J0.INSTANCE.j(), null, 1, null);
            if (z2) {
                Tp.a.a.b(new C1946q(4));
            }
            SP.a.c();
            return arrayList;
        }

        public Companion() {
        }
    }

    static {
        A aB = V0.b((A0) null, 1, (Object) null);
        c = aB;
        d = N.a(d0.a().plus(aB));
        e = N.a(s0.c(FK.g.a.a()).plus(aB));
    }
}
