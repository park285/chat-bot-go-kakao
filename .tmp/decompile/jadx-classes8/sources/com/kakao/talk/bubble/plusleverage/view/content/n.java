package com.kakao.talk.bubble.plusleverage.view.content;

import Cy0.a;
import Dr.a;
import EK.k;
import IZ.V1;
import Ry0.C2534m;
import an.C1582d;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.o0;
import androidx.lifecycle.v;
import bU.E;
import cn.EnumC1821a;
import com.kakao.talk.activity.browser.BizInAppBrowserActivity;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.component.PlusAutoLanding;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButton;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonType;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusServiceSetting;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.view.component.PlusCountDownLinearLayout;
import com.kakao.talk.bubble.plusleverage.view.content.n;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.imagekiller.e;
import com.kakao.talk.imagekiller.h;
import com.kakao.talk.imagekiller.j;
import com.kakao.talk.model.kakaolink.b;
import com.kakao.talk.plusfriend.util.PlusFriendProfileResult;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.KLinkify;
import com.kakao.talk.widget.CenterImageSpan;
import com.kakao.talk.widget.ProfileView;
import eA.C1938i;
import em.t;
import iq.EnumC2825b;
import iy0.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jp.C2844b;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0710j;
import ry0.C2730t;
import ry0.C2804o0;
import ry0.C3093Z;
import ry0.M;
import ry0.O;
import ry0.d0;

/* JADX INFO: compiled from: PlusLeverageViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u0000 \u0083\u00022\u00020\u0001:\u0002\u009e\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ'\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J)\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b/\u00100J#\u00103\u001a\b\u0012\u0004\u0012\u00020#012\f\u00102\u001a\b\u0012\u0004\u0012\u00020#01H\u0002¢\u0006\u0004\b3\u00104J!\u00108\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010%2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J#\u0010:\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010%2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b:\u0010;J#\u0010<\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010%2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u00020\b2\u0006\u00105\u001a\u00020%H\u0002¢\u0006\u0004\b=\u0010>J \u0010?\u001a\u00020\b2\u0006\u00105\u001a\u00020%2\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b?\u0010@J\u001a\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\bB\u0010CJ*\u0010G\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010E\u001a\u00020D2\b\u0010\"\u001a\u0004\u0018\u00010FH\u0082@¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020D2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\b2\u0006\u0010I\u001a\u00020D2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bL\u0010KJ\u0012\u0010M\u001a\u0004\u0018\u00010AH\u0082@¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\bH\u0002¢\u0006\u0004\bO\u0010\nJ\u001f\u0010Q\u001a\u00020\b2\u0006\u0010)\u001a\u00020P2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010S\u001a\u00020\u0017H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0017H\u0002¢\u0006\u0004\bV\u0010WJ#\u0010X\u001a\b\u0012\u0004\u0012\u00020#012\f\u00102\u001a\b\u0012\u0004\u0012\u00020#01H\u0002¢\u0006\u0004\bX\u00104J)\u0010Z\u001a\u00020\b2\u0006\u00107\u001a\u00020#2\b\u00105\u001a\u0004\u0018\u00010%2\u0006\u0010Y\u001a\u00020!H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\\\u0010WJ\u0011\u0010]\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0017H\u0016¢\u0006\u0004\b_\u0010WJ\u000f\u0010`\u001a\u0004\u0018\u00010D¢\u0006\u0004\b`\u0010aJ\r\u0010b\u001a\u00020\u0017¢\u0006\u0004\bb\u0010WJ\r\u0010c\u001a\u00020\u0017¢\u0006\u0004\bc\u0010WJ\r\u0010d\u001a\u00020\u0017¢\u0006\u0004\bd\u0010WJ\r\u0010e\u001a\u00020\u0017¢\u0006\u0004\be\u0010WJ\r\u0010f\u001a\u00020\u0017¢\u0006\u0004\bf\u0010WJ\r\u0010g\u001a\u00020\u0017¢\u0006\u0004\bg\u0010WJ\r\u0010h\u001a\u00020\u0017¢\u0006\u0004\bh\u0010WJ\r\u0010i\u001a\u00020\u0017¢\u0006\u0004\bi\u0010WJ\r\u0010j\u001a\u00020\u0017¢\u0006\u0004\bj\u0010WJ\r\u0010k\u001a\u00020\u0017¢\u0006\u0004\bk\u0010WJ\r\u0010l\u001a\u00020\u0017¢\u0006\u0004\bl\u0010WJ\r\u0010m\u001a\u00020\u0017¢\u0006\u0004\bm\u0010WJ\r\u0010n\u001a\u00020\u0017¢\u0006\u0004\bn\u0010WJ\r\u0010o\u001a\u00020\u0017¢\u0006\u0004\bo\u0010WJ\r\u0010p\u001a\u00020\u0017¢\u0006\u0004\bp\u0010WJ/\u0010x\u001a\u00020\b2\u0006\u0010r\u001a\u00020q2\b\u0010t\u001a\u0004\u0018\u00010s2\u0006\u0010u\u001a\u00020\u00172\u0006\u0010w\u001a\u00020v¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bz\u0010\u000eJ\u0017\u0010{\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b{\u0010\u000eJ\u0017\u0010|\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b|\u0010\u000eJ\u001f\u0010~\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010}\u001a\u00020\u0017¢\u0006\u0004\b~\u0010UJ\u001f\u0010\u007f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010}\u001a\u00020\u0017¢\u0006\u0004\b\u007f\u0010UJ\u0019\u0010\u0080\u0001\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u000eJ\u0019\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u000eJ-\u0010\u0087\u0001\u001a\u00020\b2\u0007\u00105\u001a\u00030\u0082\u00012\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J1\u0010\u008a\u0001\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010%2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u0017H\u0007¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001a\u0010\u008e\u0001\u001a\u00020\b2\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J(\u0010\u0092\u0001\u001a\u00020\b2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J2\u0010\u0094\u0001\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u000b2\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020#\u0018\u0001012\u0006\u0010\"\u001a\u00020!H\u0004¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J2\u0010\u0096\u0001\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u000b2\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020#\u0018\u0001012\u0006\u0010\"\u001a\u00020!H\u0004¢\u0006\u0006\b\u0096\u0001\u0010\u0095\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u0097\u0001\u0010WJ\u001d\u0010\u0099\u0001\u001a\u00020\b2\t\u00105\u001a\u0005\u0018\u00010\u0098\u0001H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J'\u0010\u009c\u0001\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010%2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001R(\u0010\u0003\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R)\u0010ª\u0001\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R*\u0010²\u0001\u001a\u00030«\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R,\u0010º\u0001\u001a\u0005\u0018\u00010³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R)\u0010r\u001a\u00020q2\u0007\u0010»\u0001\u001a\u00020q8\u0006@BX\u0086.¢\u0006\u0010\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R-\u0010t\u001a\u0004\u0018\u00010s2\t\u0010»\u0001\u001a\u0004\u0018\u00010s8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001R'\u0010u\u001a\u00020\u00172\u0007\u0010»\u0001\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bÄ\u0001\u0010g\u001a\u0005\bÅ\u0001\u0010WR)\u0010w\u001a\u00020v2\u0007\u0010»\u0001\u001a\u00020v8\u0006@BX\u0086.¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\b¥\u0001\u0010È\u0001R\u0018\u0010Ì\u0001\u001a\u00030É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R%\u0010}\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÍ\u0001\u0010g\u001a\u0004\b}\u0010W\"\u0006\bÎ\u0001\u0010Ï\u0001R)\u0010Ö\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R,\u0010Þ\u0001\u001a\u0005\u0018\u00010×\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R+\u0010â\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010Ñ\u0001\u001a\u0006\bà\u0001\u0010Ó\u0001\"\u0006\bá\u0001\u0010Õ\u0001R)\u0010é\u0001\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R*\u0010ñ\u0001\u001a\u00030ê\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bë\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001\"\u0006\bï\u0001\u0010ð\u0001R!\u0010÷\u0001\u001a\u00030ò\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001R\u0018\u0010û\u0001\u001a\u00030ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R(\u0010þ\u0001\u001a\u00020\u00172\u0007\u0010»\u0001\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bü\u0001\u0010g\u001a\u0005\bý\u0001\u0010WR\u0016\u0010\u0080\u0002\u001a\u00020\u00178DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bÿ\u0001\u0010WR\u0013\u0010\u0082\u0002\u001a\u00020\u00178F¢\u0006\u0007\u001a\u0005\b\u0081\u0002\u0010W¨\u0006\u0084\u0002"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "info", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;)V", "", "Z0", "()V", "Landroid/view/ViewGroup;", "layout", "o1", "(Landroid/view/ViewGroup;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "", "clickPos", "C0", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Ljava/lang/String;)V", "B0", "url", "", "j0", "(Ljava/lang/String;)Z", "execUrl", "isExternalUrl", "A0", "(Ljava/lang/String;Z)Z", "jumpUrl", "t0", "viewGroup", "", "buttonType", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListItem", "Landroid/view/View;", "F", "(Landroid/view/ViewGroup;ILcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;)Landroid/view/View;", "Landroid/widget/LinearLayout;", "buttonContainer", "isHighlightButton", "T0", "(Landroid/widget/LinearLayout;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;Z)V", "Lcom/kakao/talk/bubble/plusleverage/view/component/PlusCountDownLinearLayout;", "animatedLinearLayout", "I0", "(Lcom/kakao/talk/bubble/plusleverage/view/component/PlusCountDownLinearLayout;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;)V", "", "buttonListItems", "L", "(Ljava/util/List;)Ljava/util/List;", "view", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;", "button", "G0", "(Landroid/view/View;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;)V", "M0", "(Landroid/view/View;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "O0", "D0", "(Landroid/view/View;)V", "h1", "(Landroid/view/View;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButton;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/Friend;", "v0", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "channelId", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;", "B", "(Landroid/content/Context;JLcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profileId", "f1", "(JLandroid/content/Context;)V", "v", "u0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i1", "Landroid/widget/RelativeLayout;", "d1", "(Landroid/widget/RelativeLayout;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;)V", "isVisible", "R0", "(Landroid/view/ViewGroup;Z)V", "y0", "()Z", "W", "index", "m1", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;Landroid/view/View;I)V", "g0", "G", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "h0", "U", "()Ljava/lang/Long;", "r0", "p0", "i0", "c0", "s0", "Z", "d0", "o0", "e0", "f0", "k0", "l0", "a0", "b0", "A", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "isMineChatLog", "LOp/c;", "chatMessageType", "U0", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;ZLOp/c;)V", "y", "z", "p1", "isBrightBackground", "j1", "k1", "x", "n1", "Landroid/widget/ImageView;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "Landroid/widget/ImageView$ScaleType;", "scaleType", "w0", "(Landroid/widget/ImageView;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Landroid/widget/ImageView$ScaleType;)V", "useDefaultLink", "V0", "(Landroid/view/View;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Z)V", "Ljava/lang/Runnable;", "success", "F0", "(Ljava/lang/Runnable;)V", "clickUrl", "clickPosition", "E0", "(Ljava/lang/String;Ljava/lang/String;)V", "l1", "(Landroid/view/ViewGroup;Ljava/util/List;I)Z", "w", "z0", "Landroid/widget/TextView;", "E", "(Landroid/widget/TextView;)V", "name", "Y0", "(Landroid/view/View;Ljava/lang/String;)V", "a", "Landroid/content/Context;", "K", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "b", "I", "M", "()I", "setFooterType", "(I)V", "footerType", "Landroid/view/LayoutInflater;", "c", "Landroid/view/LayoutInflater;", "Q", "()Landroid/view/LayoutInflater;", "setInflater", "(Landroid/view/LayoutInflater;)V", "inflater", "Landroid/view/View$OnLongClickListener;", "d", "Landroid/view/View$OnLongClickListener;", "S", "()Landroid/view/View$OnLongClickListener;", "a1", "(Landroid/view/View$OnLongClickListener;)V", "onLongClickListener", "value", "e", "Lhp/t;", "J", "()Lhp/t;", "f", "Lcom/kakao/talk/db/model/chatlog/c;", "H", "()Lcom/kakao/talk/db/model/chatlog/c;", "g", "m0", "h", "LOp/c;", "()LOp/c;", "Landroid/graphics/Bitmap$Config;", "i", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "j", "Q0", "(Z)V", "k", "Ljava/lang/String;", "X", "()Ljava/lang/String;", "e1", "(Ljava/lang/String;)V", "searchKeyword", "LBf/n;", "l", "LBf/n;", "V", "()LBf/n;", "c1", "(LBf/n;)V", "recyclerItem", "m", "T", "b1", "pollType", "n", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "R", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "setLeverageInfo", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;)V", "leverageInfo", "Lcom/kakao/talk/imagekiller/h;", "o", "Lcom/kakao/talk/imagekiller/h;", "P", "()Lcom/kakao/talk/imagekiller/h;", "setImageHttpWorker", "(Lcom/kakao/talk/imagekiller/h;)V", "imageHttpWorker", "LyK/e;", "p", "Lkotlin/Lazy;", "O", "()LyK/e;", "iconImageLoader", "LCy0/a;", "q", "LCy0/a;", "addChannelMutex", "r", "N", "hasAutoLanding", "q0", "isTest", "n0", "isShownAutoLanding", "s", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int t = 8;

    @SuppressLint({"NonConstantResourceId"})
    public static final int u = 2131365859;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int footerType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public LayoutInflater inflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public View.OnLongClickListener onLongClickListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public C2730t chatRoom;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isMineChatLog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Op.c chatMessageType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Bitmap.Config bitmapConfig;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isBrightBackground;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String searchKeyword;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Bf.n recyclerItem;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public String pollType;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public PlusLeverageInfo leverageInfo;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public com.kakao.talk.imagekiller.h imageHttpWorker;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy iconImageLoader;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Cy0.a addChannelMutex;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean hasAutoLanding;

    /* JADX INFO: renamed from: com.kakao.talk.bubble.plusleverage.view.content.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/n$a;", "", "<init>", "()V", "", "plusLeverageLogTagId", "I", "a", "()I", "FOOTER_TYPE_NONE", "FOOTER_TYPE_AD", "FOOTER_TYPE_SERVICE", "FOOTER_TYPE_BRANDTALK", "MAX_SIZE_ITL", "BUTTON_TYPE_HORIZONTAL", "", "LOCK", "Z", "UNLOCK", "", "BRANDTALK_SID", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return n.u;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[b.h.values().length];
            try {
                iArr[b.h.BOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.h.SENDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.h.RECEIVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[PlusButtonType.values().length];
            try {
                iArr2[PlusButtonType.ADDCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PlusButtonType.ADDCH2.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PlusButtonType.RICH.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PlusButtonType.AUTO_LANDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
            int[] iArr3 = new int[EnumC1821a.values().length];
            try {
                iArr3[EnumC1821a.COMMERCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[EnumC1821a.FEED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC1821a.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusLeverageViewItem$addChannelDirectly$1", f = "PlusLeverageViewItem.kt", l = {1095}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Context D;
        public final /* synthetic */ long E;
        public final /* synthetic */ Map<String, String> F;
        public final /* synthetic */ n G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, long j, Map<String, String> map, n nVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.D = context;
            this.E = j;
            this.F = map;
            this.G = nVar;
        }

        public static final void b(n nVar) {
            nVar.i1();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                E e = E.a;
                Context context = this.D;
                final n nVar = this.G;
                Runnable runnable = new Runnable() { // from class: jn.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        n.c.b(nVar);
                    }
                };
                long j = this.E;
                Map<String, String> map = this.F;
                this.C = 1;
                cVar = this;
                obj = e.t(context, runnable, j, map, cVar);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                cVar = this;
            }
            Result result = (Result) obj;
            if (result != null) {
                Object objJ = result.j();
                n nVar2 = cVar.G;
                Context context2 = cVar.D;
                if (Result.h(objJ)) {
                    ((Boolean) objJ).getClass();
                    nVar2.i1();
                    C3093Z.g(2132018672, 0, context2, 0L, 10, null);
                }
                n nVar3 = cVar.G;
                Context context3 = cVar.D;
                if (Result.e(objJ) != null) {
                    nVar3.i1();
                    C3093Z.g(2132019104, 0, context3, 0L, 10, null);
                }
                Result.a(objJ);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusLeverageViewItem", f = "PlusLeverageViewItem.kt", l = {1042}, m = "checkChannelProfile")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return n.this.B(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lcom/kakao/talk/db/model/Friend;", "<anonymous>", "(Lry0/M;)Lcom/kakao/talk/db/model/Friend;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusLeverageViewItem$loadChannelFriend$2", f = "PlusLeverageViewItem.kt", l = {}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Friend>, Object> {
        public int C;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return n.this.J().i0();
        }

        public final Object invoke(M m, Continuation<? super Friend> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusLeverageViewItem", f = "PlusLeverageViewItem.kt", l = {1011}, m = "loadChannelToAdd")
    public static final class f extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return n.this.v0(null, this);
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014¨\u0006\u001d"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/n$g", "Lcom/kakao/talk/model/kakaolink/b$c;", "Lorg/json/JSONObject;", "b", "()Lorg/json/JSONObject;", "Lcom/kakao/talk/model/kakaolink/b$i;", "a", "Lcom/kakao/talk/model/kakaolink/b$i;", "getType", "()Lcom/kakao/talk/model/kakaolink/b$i;", "type", "", "Lcom/kakao/talk/model/kakaolink/b$d;", "[Lcom/kakao/talk/model/kakaolink/b$d;", "c", "()[Lcom/kakao/talk/model/kakaolink/b$d;", "actionInfos", "", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "url", "", "d", "Z", "()Z", "isAuth", "e", "dlgMsg", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements b.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final b.i type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final b.d[] actionInfos;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean isAuth;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String dlgMsg;

        public g(PlusLink plusLink) {
            this.type = b.i.Companion.a(plusLink.getLat());
            String lca = plusLink.getLca();
            this.url = (lca == null || StringsKt__StringsKt.z0(lca)) ? plusLink.getLmo() : plusLink.getLca();
            this.isAuth = plusLink.g();
            this.dlgMsg = plusLink.getLad();
        }

        public JSONObject b() throws JSONException {
            return null;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public b.d[] getActionInfos() {
            return this.actionInfos;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsAuth() {
            return this.isAuth;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public String getDlgMsg() {
            return this.dlgMsg;
        }

        public b.i getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusLeverageViewItem$setAddChClickListener$1$1", f = "PlusLeverageViewItem.kt", l = {924}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ View E;
        public final /* synthetic */ PlusButton F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(View view, PlusButton plusButton, Continuation<? super h> continuation) {
            super(2, continuation);
            this.E = view;
            this.F = plusButton;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new h(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                n nVar = n.this;
                View view = this.E;
                PlusButton plusButton = this.F;
                this.C = 1;
                if (nVar.h1(view, plusButton, this) == objF) {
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

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/n$i", "LbU/E$b;", "", "b", "()V", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements E.b {
        public final /* synthetic */ Context b;

        public i(Context context) {
            this.b = context;
        }

        public void a() {
            if (n.this.addChannelMutex.h()) {
                a.a.c(n.this.addChannelMutex, (Object) null, 1, (Object) null);
            }
            C3093Z.g(2132019104, 0, this.b, 0L, 10, null);
        }

        public void b() {
            if (n.this.addChannelMutex.h()) {
                a.a.c(n.this.addChannelMutex, (Object) null, 1, (Object) null);
            }
            C3093Z.g(2132023850, 0, this.b, 0L, 10, null);
        }
    }

    /* JADX INFO: compiled from: PlusLeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusLeverageViewItem$tryStartAddChannelProcess$2", f = "PlusLeverageViewItem.kt", l = {998, 1004}, m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public int E;
        public /* synthetic */ Object F;
        public final /* synthetic */ View H;
        public final /* synthetic */ PlusButton I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(View view, PlusButton plusButton, Continuation<? super j> continuation) {
            super(2, continuation);
            this.H = view;
            this.I = plusButton;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = n.this.new j(this.H, this.I, continuation);
            jVar.F = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
        
            if (r6.B(r7, r8, r10, r11) == r0) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r13.E
                java.lang.String r2 = "getContext(...)"
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L34
                if (r1 == r4) goto L24
                if (r1 != r3) goto L1c
                kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L17
                r11 = r13
                goto L94
            L17:
                r0 = move-exception
                r14 = r0
                r11 = r13
                goto La1
            L1c:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L24:
                java.lang.Object r1 = r13.D
                com.kakao.talk.bubble.plusleverage.model.component.PlusButton r1 = (com.kakao.talk.bubble.plusleverage.model.component.PlusButton) r1
                java.lang.Object r4 = r13.C
                android.view.View r4 = (android.view.View) r4
                java.lang.Object r6 = r13.F
                com.kakao.talk.bubble.plusleverage.view.content.n r6 = (com.kakao.talk.bubble.plusleverage.view.content.n) r6
                kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L17
                goto L6b
            L34:
                kotlin.ResultKt.b(r14)
                java.lang.Object r14 = r13.F
                ry0.M r14 = (ry0.M) r14
                com.kakao.talk.bubble.plusleverage.view.content.n r14 = com.kakao.talk.bubble.plusleverage.view.content.n.this
                Cy0.a r14 = com.kakao.talk.bubble.plusleverage.view.content.n.q(r14)
                boolean r14 = Cy0.a.a.b(r14, r5, r4, r5)
                if (r14 != 0) goto L4a
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            L4a:
                com.kakao.talk.bubble.plusleverage.view.content.n r6 = com.kakao.talk.bubble.plusleverage.view.content.n.this
                android.view.View r14 = r13.H
                com.kakao.talk.bubble.plusleverage.model.component.PlusButton r1 = r13.I
                kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L9e
                android.content.Context r7 = r14.getContext()     // Catch: java.lang.Throwable -> L9e
                kotlin.jvm.internal.Intrinsics.i(r7, r2)     // Catch: java.lang.Throwable -> L9e
                r13.F = r6     // Catch: java.lang.Throwable -> L9e
                r13.C = r14     // Catch: java.lang.Throwable -> L9e
                r13.D = r1     // Catch: java.lang.Throwable -> L9e
                r13.E = r4     // Catch: java.lang.Throwable -> L9e
                java.lang.Object r4 = com.kakao.talk.bubble.plusleverage.view.content.n.s(r6, r7, r13)     // Catch: java.lang.Throwable -> L9e
                if (r4 != r0) goto L68
                goto L93
            L68:
                r12 = r4
                r4 = r14
                r14 = r12
            L6b:
                com.kakao.talk.db.model.Friend r14 = (com.kakao.talk.db.model.Friend) r14     // Catch: java.lang.Throwable -> L9e
                if (r14 != 0) goto L75
                com.kakao.talk.bubble.plusleverage.view.content.n.u(r6)     // Catch: java.lang.Throwable -> L17
                kotlin.Unit r13 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L17
                return r13
            L75:
                android.content.Context r7 = r4.getContext()     // Catch: java.lang.Throwable -> L9e
                kotlin.jvm.internal.Intrinsics.i(r7, r2)     // Catch: java.lang.Throwable -> L9e
                long r8 = r14.getId()     // Catch: java.lang.Throwable -> L9e
                com.kakao.talk.bubble.plusleverage.model.component.PlusButtonType r10 = r1.getType()     // Catch: java.lang.Throwable -> L9e
                r13.F = r5     // Catch: java.lang.Throwable -> L9e
                r13.C = r5     // Catch: java.lang.Throwable -> L9e
                r13.D = r5     // Catch: java.lang.Throwable -> L9e
                r13.E = r3     // Catch: java.lang.Throwable -> L9e
                r11 = r13
                java.lang.Object r13 = com.kakao.talk.bubble.plusleverage.view.content.n.p(r6, r7, r8, r10, r11)     // Catch: java.lang.Throwable -> L9b
                if (r13 != r0) goto L94
            L93:
                return r0
            L94:
                kotlin.Unit r13 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L9b
                java.lang.Object r13 = kotlin.Result.b(r13)     // Catch: java.lang.Throwable -> L9b
                goto Lab
            L9b:
                r0 = move-exception
            L9c:
                r14 = r0
                goto La1
            L9e:
                r0 = move-exception
                r11 = r13
                goto L9c
            La1:
                kotlin.Result$Companion r13 = kotlin.Result.D
                java.lang.Object r13 = kotlin.ResultKt.a(r14)
                java.lang.Object r13 = kotlin.Result.b(r13)
            Lab:
                com.kakao.talk.bubble.plusleverage.view.content.n r14 = com.kakao.talk.bubble.plusleverage.view.content.n.this
                java.lang.Throwable r13 = kotlin.Result.e(r13)
                if (r13 == 0) goto Lb6
                com.kakao.talk.bubble.plusleverage.view.content.n.u(r14)
            Lb6:
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.view.content.n.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public n(Context context, PlusLeverageInfo plusLeverageInfo) {
        Intrinsics.j(context, "context");
        this.context = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.i(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.bitmapConfig = config;
        this.searchKeyword = "";
        this.leverageInfo = plusLeverageInfo == null ? C2534m.j() : plusLeverageInfo;
        this.imageHttpWorker = new com.kakao.talk.imagekiller.h(App.I.a());
        this.iconImageLoader = LazyKt__LazyJVMKt.b(new Function0() { // from class: jn.s
            public final Object invoke() {
                return com.kakao.talk.bubble.plusleverage.view.content.n.Y();
            }
        });
        this.addChannelMutex = Cy0.g.b(false, 1, (Object) null);
        com.kakao.talk.imagekiller.h hVar = this.imageHttpWorker;
        hVar.v(com.kakao.talk.imagekiller.e.i(e.b.Thumbnail));
        hVar.F(config);
        hVar.w(false);
    }

    public static final Unit C(PlusButtonType plusButtonType, n nVar, long j2, Context context, PlusFriendProfileResult plusFriendProfileResult) {
        Intrinsics.j(plusFriendProfileResult, "<unused var>");
        if (plusButtonType == PlusButtonType.ADDCH2) {
            nVar.v(j2, context);
        } else {
            nVar.f1(j2, context);
        }
        return Unit.a;
    }

    public static final Unit D(n nVar) {
        nVar.i1();
        return Unit.a;
    }

    public static final void H0(n nVar, View view, PlusButton plusButton, View view2) {
        v vVarA;
        nVar.D0(view);
        Intrinsics.g(view2);
        B bA = o0.a(view2);
        if (bA == null || (vVarA = C.a(bA)) == null) {
            return;
        }
        ry0.i.d(vVarA, (CoroutineContext) null, (O) null, nVar.new h(view, plusButton, null), 3, (Object) null);
    }

    public static final boolean J0(PlusButtonListItem plusButtonListItem) {
        PlusButton button;
        PlusAutoLanding autoLanding;
        PlusButton button2 = plusButtonListItem.getButton();
        if (button2 == null || !button2.isValid() || (button = plusButtonListItem.getButton()) == null || (autoLanding = button.getAutoLanding()) == null || !autoLanding.isValid()) {
            return false;
        }
        PlusLink link = plusButtonListItem.getLink();
        return N20.c.h(link != null ? link.getLmo() : null);
    }

    public static final Unit K0(n nVar, PlusButtonListItem plusButtonListItem) {
        String lmo;
        com.kakao.talk.db.model.chatlog.c cVar = nVar.chatLog;
        if (cVar != null) {
            cVar.v.x0(true);
            com.kakao.talk.db.model.chatlog.d.a.k2(cVar);
        }
        String strD = nVar.leverageInfo.d();
        String strN = nVar.leverageInfo.n();
        PlusLink link = plusButtonListItem.getLink();
        if (link == null || (lmo = link.getLmo()) == null) {
            return Unit.a;
        }
        Context context = nVar.context;
        context.startActivity(BizInAppBrowserActivity.V1.b(context, if.a.d.a(lmo, strD, strN), "al"));
        return Unit.a;
    }

    public static final void L0(n nVar) {
        Tp.a aVar = Tp.a.a;
        com.kakao.talk.db.model.chatlog.c cVar = nVar.chatLog;
        aVar.b(new eA.M(5, cVar != null ? Long.valueOf(cVar.getId()) : null));
    }

    public static final Unit N0(n nVar, String str, View view) {
        Object tag = ((PlusCountDownLinearLayout) view).getTag(u);
        nVar.E0(str, tag instanceof String ? (String) tag : null);
        return Unit.a;
    }

    public static final void P0(n nVar, String str, View view, String str2, String str3, View view2) {
        Object tag = view.getTag(u);
        nVar.E0(str, tag instanceof String ? (String) tag : null);
        Context context = nVar.context;
        context.startActivity(BizInAppBrowserActivity.V1.b(context, if.a.d.a(str, str2, str3), "cl"));
    }

    public static /* synthetic */ void S0(n nVar, ViewGroup viewGroup, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setButtonContainerVisibility");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        nVar.R0(viewGroup, z);
    }

    public static /* synthetic */ void W0(n nVar, View view, PlusLink plusLink, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setClickListener");
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        nVar.V0(view, plusLink, z);
    }

    public static final void X0(View view, n nVar, PlusLink plusLink, boolean z, View view2) {
        if (s50.b.b(500L, Integer.valueOf(view.hashCode())) && nVar.g0()) {
            String str = null;
            if (plusLink != null && !plusLink.isValid()) {
                plusLink = null;
            }
            if (z) {
                PlusLink plusLinkG = nVar.G();
                if (plusLinkG == null || !plusLinkG.isValid()) {
                    plusLinkG = nVar.leverageInfo.getLink();
                }
                if (plusLink == null) {
                    plusLink = plusLinkG;
                }
            }
            if (plusLink == null || !C2534m.f(nVar.leverageInfo)) {
                P40.a.a.d(view);
                return;
            }
            int i2 = u;
            if (view2.getTag(i2) != null) {
                Object tag = view2.getTag(i2);
                Intrinsics.h(tag, "null cannot be cast to non-null type kotlin.String");
                str = (String) tag;
            }
            String lat = plusLink.getLat();
            if (lat == null || StringsKt__StringsKt.z0(lat)) {
                nVar.B0(plusLink, str);
            } else {
                nVar.C0(plusLink, str);
            }
        }
    }

    public static final yK.e Y() {
        return yK.c.a.f().f().l(2131234134);
    }

    public static final void g1(n nVar) {
        if (nVar.addChannelMutex.h()) {
            a.a.c(nVar.addChannelMutex, (Object) null, 1, (Object) null);
        }
    }

    public static final void x0(n nVar, ImageView.ScaleType scaleType, ImageView imageView, boolean z, h.a aVar) {
        if (z) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setImageDrawable(new ColorDrawable(D2.b.getColor(nVar.context, 2131099885)));
        }
    }

    public final boolean A() {
        return !b0();
    }

    public final boolean A0(String execUrl, boolean isExternalUrl) {
        if (execUrl == null || execUrl.length() == 0 || s.W(execUrl, "file://", true)) {
            return false;
        }
        Uri uri = Uri.parse(execUrl);
        k.a aVar = EK.k.a;
        Intent uri2 = null;
        if (aVar.b(uri)) {
            if (aVar.a(uri, J().y1())) {
                return true;
            }
        } else {
            if (Bh.f.R.a(execUrl)) {
                Tp.a.a.b(new C1938i(28, execUrl));
                return true;
            }
            if (isExternalUrl) {
                this.context.startActivity(Dr.c.m(uri));
                return true;
            }
            if (this.leverageInfo.P() && sP.v.a.I(execUrl)) {
                Tp.a.a.b(new C1938i(29, new Object[]{execUrl, -1L}));
                return true;
            }
            if (t.a().i().getDrawerModuleUtils().l(uri)) {
                com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
                if (cVar != null) {
                    Uri uriBuild = uri.buildUpon().appendQueryParameter("token", cVar.getMessage()).appendQueryParameter("create_date", t.a().i().getDrawerModuleUtils().t(cVar.get_attachmentJson())).build();
                    IntentUtils intentUtils = IntentUtils.a;
                    Context context = this.context;
                    Intrinsics.g(uriBuild);
                    this.context.startActivity(intentUtils.A(context, uriBuild));
                }
                return true;
            }
            HashMap map = new HashMap();
            map.put("BillingReferer", "talk_chatroom_msg");
            map.put("chatRoomId", String.valueOf(J().getId()));
            com.kakao.talk.db.model.chatlog.c cVar2 = this.chatLog;
            if (cVar2 != null) {
                String strH1 = cVar2.getMessage();
                if (strH1 == null) {
                    strH1 = "";
                }
                map.put("message", strH1);
                String attachment = cVar2.getAttachment();
                map.put("attachment", attachment != null ? attachment : "");
                map.put("chatLogType", String.valueOf(cVar2.getType()));
            }
            if (this instanceof com.kakao.talk.bubble.plusleverage.view.content.e) {
                map.put("cardPosition", String.valueOf(((com.kakao.talk.bubble.plusleverage.view.content.e) this).getCardPosition()));
                map.put("carouselType", this.leverageInfo.getCarouselType());
            }
            if (Intrinsics.e("kakaobot", uri.getScheme())) {
                gf.f fVar = gf.f.a;
                com.kakao.talk.db.model.chatlog.c cVar3 = this.chatLog;
                String supplement = cVar3 != null ? cVar3.getSupplement() : null;
                com.kakao.talk.db.model.chatlog.c cVar4 = this.chatLog;
                return fVar.A(uri, supplement, cVar4 != null ? cVar4.getChatRefererType() : null, this.context, map);
            }
            if (Dr.c.a(Uri.parse(execUrl), this.context, map, true, a.c.a)) {
                gf.f fVar2 = gf.f.a;
                com.kakao.talk.db.model.chatlog.c cVar5 = this.chatLog;
                String supplement2 = cVar5 != null ? cVar5.getSupplement() : null;
                com.kakao.talk.db.model.chatlog.c cVar6 = this.chatLog;
                fVar2.G(supplement2, cVar6 != null ? cVar6.getChatRefererType() : null, Uri.parse(execUrl));
                return true;
            }
        }
        if (s.Y(execUrl, "intent://", false, 2, (Object) null)) {
            try {
                uri2 = Intent.parseUri(execUrl, 1);
            } catch (Exception unused) {
            }
        } else {
            uri2 = (s.Y(execUrl, "http", false, 2, (Object) null) || s.Y(execUrl, "https", false, 2, (Object) null)) ? IntentUtils.F(this.context, execUrl, O3.C(J()), "cl") : new Intent("android.intent.action.VIEW", Uri.parse(execUrl));
        }
        if (uri2 != null) {
            uri2.addFlags(Op.c.SECRET_CHAT_TYPE);
            try {
                this.context.startActivity(uri2);
                return true;
            } catch (ActivityNotFoundException unused2) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(final android.content.Context r17, final long r18, final com.kakao.talk.bubble.plusleverage.model.component.PlusButtonType r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            r16 = this;
            r2 = r16
            r0 = r21
            boolean r1 = r0 instanceof com.kakao.talk.bubble.plusleverage.view.content.n.d
            if (r1 == 0) goto L18
            r1 = r0
            com.kakao.talk.bubble.plusleverage.view.content.n$d r1 = (com.kakao.talk.bubble.plusleverage.view.content.n.d) r1
            int r3 = r1.G
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r1.G = r3
        L16:
            r12 = r1
            goto L1e
        L18:
            com.kakao.talk.bubble.plusleverage.view.content.n$d r1 = new com.kakao.talk.bubble.plusleverage.view.content.n$d
            r1.<init>(r0)
            goto L16
        L1e:
            java.lang.Object r0 = r12.E
            java.lang.Object r15 = rx0.a.f()
            int r1 = r12.G
            r6 = 1
            if (r1 == 0) goto L42
            if (r1 != r6) goto L3a
            java.lang.Object r1 = r12.D
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r2 = r12.C
            com.kakao.talk.bubble.plusleverage.view.content.n r2 = (com.kakao.talk.bubble.plusleverage.view.content.n) r2
            kotlin.ResultKt.b(r0)
            r3 = r1
            r1 = r0
            r0 = r2
            goto L79
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            kotlin.ResultKt.b(r0)
            EU.l r7 = EU.l.a
            java.lang.String r8 = java.lang.String.valueOf(r18)
            jn.B r0 = new jn.B
            r5 = r17
            r3 = r18
            r1 = r20
            r0.<init>()
            r5 = r0
            r0 = r2
            jn.C r10 = new jn.C
            r10.<init>()
            r12.C = r0
            r3 = r17
            r12.D = r3
            r12.G = r6
            r6 = 0
            r2 = r7
            r7 = 0
            r4 = r8
            r8 = 0
            r9 = 0
            java.lang.String r11 = "add_friend"
            r13 = 120(0x78, float:1.68E-43)
            r14 = 0
            java.lang.Object r1 = EU.l.f(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r1 != r15) goto L77
            return r15
        L77:
            r3 = r17
        L79:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L90
            r6 = 10
            r7 = 0
            r1 = 2132019371(0x7f1408ab, float:1.9677075E38)
            r2 = 0
            r4 = 0
            ry0.C3093Z.g(r1, r2, r3, r4, r6, r7)
            r0.i1()
        L90:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.view.content.n.B(android.content.Context, long, com.kakao.talk.bubble.plusleverage.model.component.PlusButtonType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void B0(PlusLink link, String clickPos) {
        String lca = link.getLca();
        Pair<String, Boolean> pair = (lca == null || StringsKt__StringsKt.z0(lca)) ? null : new Pair<>(link.getLca(), Boolean.FALSE);
        Pair<String, Boolean> pairB = hn.b.b(this.leverageInfo, link);
        String strA = hn.b.a(this.leverageInfo, link);
        Pair<String, Boolean> pair2 = strA != null ? new Pair<>(strA, Boolean.FALSE) : null;
        if (pair == null) {
            pair = pairB;
        }
        if (j0((String) pair.g())) {
            Objects.toString(pair.g());
            return;
        }
        if (!A0((String) pair.g(), ((Boolean) pair.h()).booleanValue())) {
            if (pair2 != null) {
                pairB = pair2;
            }
            CharSequence charSequence = (CharSequence) pairB.g();
            if (charSequence != null && !StringsKt__StringsKt.z0(charSequence)) {
                t0((String) pairB.g(), ((Boolean) pairB.h()).booleanValue());
            }
            pair = pairB;
        }
        E0((String) pair.g(), clickPos);
    }

    public final void C0(PlusLink link, String clickPos) {
        g gVar = new g(link);
        com.kakao.talk.model.kakaolink.a aVar = com.kakao.talk.model.kakaolink.a.a;
        Context context = this.context;
        Intrinsics.h(context, "null cannot be cast to non-null type android.app.Activity");
        aVar.p(gVar, (Activity) context, J(), this.chatLog, (String) null, this.leverageInfo.getServiceId());
        E0(gVar.getUrl(), clickPos);
    }

    public final void D0(View view) {
        int i2 = u;
        if (view.getTag(i2) != null) {
            Object tag = view.getTag(i2);
            Intrinsics.h(tag, "null cannot be cast to non-null type kotlin.String");
            E0("", (String) tag);
        }
    }

    public void E(TextView view) {
        if (view != null) {
            view.setTag(2131366372, null);
        }
    }

    public void E0(String clickUrl, String clickPosition) {
        C1582d c1582d = C1582d.a;
        C2730t c2730tJ = J();
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        c1582d.e(c2730tJ, cVar != null ? cVar.getId() : 0L, I().getValue(), this.isMineChatLog, this.leverageInfo, clickUrl, clickPosition, (EnumC2825b.GCM_TAG_BITS_LENGTH & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? 0 : 0, (EnumC2825b.GCM_TAG_BITS_LENGTH & 256) != 0 ? null : this.pollType);
    }

    public final View F(ViewGroup viewGroup, int buttonType, PlusButtonListItem buttonListItem) {
        PlusButton button = buttonListItem.getButton();
        if (button != null && button.m()) {
            View viewInflate = this.inflater.inflate(2131558895, viewGroup, false);
            Intrinsics.h(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
            return (RelativeLayout) viewInflate;
        }
        PlusButton button2 = buttonListItem.getButton();
        if (button2 != null && button2.i()) {
            View viewInflate2 = this.inflater.inflate(2131558911, viewGroup, false);
            Intrinsics.h(viewInflate2, "null cannot be cast to non-null type android.widget.LinearLayout");
            return (LinearLayout) viewInflate2;
        }
        if (buttonType == 0) {
            View viewInflate3 = this.inflater.inflate(2131558916, viewGroup, false);
            Intrinsics.h(viewInflate3, "null cannot be cast to non-null type android.widget.LinearLayout");
            return (LinearLayout) viewInflate3;
        }
        View viewInflate4 = this.inflater.inflate(2131558955, viewGroup, false);
        Intrinsics.h(viewInflate4, "null cannot be cast to non-null type android.widget.LinearLayout");
        return (LinearLayout) viewInflate4;
    }

    public final void F0(Runnable success) {
        Intrinsics.j(success, "success");
        C1582d c1582d = C1582d.a;
        C2730t c2730tJ = J();
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        c1582d.h(c2730tJ, cVar != null ? cVar.getId() : 0L, I().getValue(), this.isMineChatLog, this.leverageInfo, success, this.pollType);
    }

    public PlusLink G() {
        return null;
    }

    public final void G0(final View view, final PlusButton button) {
        if (view == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: jn.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.kakao.talk.bubble.plusleverage.view.content.n.H0(this.C, view, button, view2);
            }
        });
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final com.kakao.talk.db.model.chatlog.c getChatLog() {
        return this.chatLog;
    }

    public final Op.c I() {
        Op.c cVar = this.chatMessageType;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.B("chatMessageType");
        return null;
    }

    public final void I0(PlusCountDownLinearLayout animatedLinearLayout, final PlusButtonListItem buttonListItem) {
        PlusAutoLanding autoLanding;
        if (J0(buttonListItem)) {
            PlusButton button = buttonListItem.getButton();
            animatedLinearLayout.setDuration((button == null || (autoLanding = button.getAutoLanding()) == null) ? null : Long.valueOf(autoLanding.getTime()));
            animatedLinearLayout.l(new Function0() { // from class: jn.w
                public final Object invoke() {
                    return com.kakao.talk.bubble.plusleverage.view.content.n.K0(this.C, buttonListItem);
                }
            });
            animatedLinearLayout.post(new Runnable() { // from class: jn.x
                @Override // java.lang.Runnable
                public final void run() {
                    com.kakao.talk.bubble.plusleverage.view.content.n.L0(this.C);
                }
            });
        }
    }

    public final C2730t J() {
        C2730t c2730t = this.chatRoom;
        if (c2730t != null) {
            return c2730t;
        }
        Intrinsics.B("chatRoom");
        return null;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final List<PlusButtonListItem> L(List<PlusButtonListItem> buttonListItems) {
        ArrayList arrayList = new ArrayList();
        for (PlusButtonListItem plusButtonListItem : buttonListItems) {
            PlusButton button = plusButtonListItem.getButton();
            if (button != null) {
                if (ArraysKt___ArraysKt.l0(PlusButtonType.getEntries().toArray(new PlusButtonType[0]), button.getType())) {
                    PlusButtonType type = button.getType();
                    int i2 = type == null ? -1 : b.b[type.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                arrayList.add(plusButtonListItem);
                            } else if (i2 == 4 && O3.C(J())) {
                                if (this.hasAutoLanding) {
                                    arrayList.add(plusButtonListItem);
                                } else {
                                    this.hasAutoLanding = true;
                                    arrayList.add(0, plusButtonListItem);
                                }
                            }
                        } else if (O3.C(J()) && this.leverageInfo.S()) {
                            arrayList.add(plusButtonListItem);
                        }
                    } else if (O3.C(J())) {
                        arrayList.add(plusButtonListItem);
                    }
                } else if ((this.isMineChatLog && button.k()) || (!this.isMineChatLog && button.j())) {
                    PlusLink link = this.leverageInfo.getLink();
                    if ((link != null && link.isValid()) || plusButtonListItem.e()) {
                        arrayList.add(plusButtonListItem);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final int getFooterType() {
        return this.footerType;
    }

    public final void M0(final View view, PlusLink link) {
        String lmo;
        if ((view instanceof PlusCountDownLinearLayout ? (PlusCountDownLinearLayout) view : null) == null) {
            return;
        }
        if (link != null && (lmo = link.getLmo()) != null) {
            final String str = N20.c.h(lmo) ? lmo : null;
            if (str != null) {
                ((PlusCountDownLinearLayout) view).m(new Function0() { // from class: jn.A
                    public final Object invoke() {
                        return com.kakao.talk.bubble.plusleverage.view.content.n.N0(this.C, str, view);
                    }
                }, if.a.d.a(str, this.leverageInfo.d(), this.leverageInfo.n()));
                return;
            }
        }
        W0(this, view, link, false, 4, null);
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final boolean getHasAutoLanding() {
        return this.hasAutoLanding;
    }

    public final yK.e O() {
        return (yK.e) this.iconImageLoader.getValue();
    }

    public final void O0(final View view, PlusLink link) {
        String lmo;
        if (link != null && (lmo = link.getLmo()) != null) {
            if (!N20.c.h(lmo)) {
                lmo = null;
            }
            final String str = lmo;
            if (str != null) {
                final String strD = this.leverageInfo.d();
                final String strN = this.leverageInfo.n();
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: jn.z
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            com.kakao.talk.bubble.plusleverage.view.content.n.P0(this.C, str, view, strD, strN, view2);
                        }
                    });
                    return;
                }
                return;
            }
        }
        W0(this, view, link, false, 4, null);
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final com.kakao.talk.imagekiller.h getImageHttpWorker() {
        return this.imageHttpWorker;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final LayoutInflater getInflater() {
        return this.inflater;
    }

    public final void Q0(boolean z) {
        this.isBrightBackground = z;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final PlusLeverageInfo getLeverageInfo() {
        return this.leverageInfo;
    }

    public final void R0(ViewGroup buttonContainer, boolean isVisible) {
        int i2 = b.c[EnumC1821a.INSTANCE.c(this.leverageInfo).ordinal()];
        if (i2 == 1) {
            Object parent = buttonContainer.getParent();
            Intrinsics.h(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setVisibility(isVisible ? 0 : 8);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    buttonContainer.setVisibility(isVisible ? 0 : 8);
                    return;
                } else {
                    buttonContainer.setVisibility(isVisible ? 0 : 8);
                    return;
                }
            }
            if (this.leverageInfo.V()) {
                buttonContainer.setVisibility(isVisible ? 0 : 8);
                return;
            }
            Object parent2 = buttonContainer.getParent();
            Intrinsics.h(parent2, "null cannot be cast to non-null type android.view.View");
            ((View) parent2).setVisibility(isVisible ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final View.OnLongClickListener getOnLongClickListener() {
        return this.onLongClickListener;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final String getPollType() {
        return this.pollType;
    }

    public final void T0(LinearLayout buttonContainer, PlusButtonListItem buttonListItem, boolean isHighlightButton) {
        ImageView imageView;
        TextView textView;
        PlusButton button;
        com.kakao.talk.db.model.chatlog.c cVar;
        C2804o0 c2804o0;
        if (buttonListItem == null || (imageView = (ImageView) buttonContainer.findViewById(2131364182)) == null || (textView = (TextView) buttonContainer.findViewById(2131362514)) == null || (button = buttonListItem.getButton()) == null) {
            return;
        }
        String icon = button.getIcon();
        if (icon == null || StringsKt__StringsKt.z0(icon) || button.n()) {
            s50.h.e(imageView);
        } else {
            yK.e.u(O(), button.getIcon(), imageView, (yK.d) null, 4, (Object) null);
        }
        textView.setText(button.g());
        boolean z = true;
        if (button.n()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" " + this.context.getResources().getString(2132024248));
            Drawable drawable = D2.b.getDrawable(this.context, 2131231694);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                spannableStringBuilder.setSpan(new CenterImageSpan(this.context, drawable), 0, 1, 33);
            }
            textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
            G0(buttonContainer, button);
        } else {
            if (this.leverageInfo.d() == null) {
                W0(this, buttonContainer, buttonListItem.getLink(), false, 4, null);
            } else if (button.i()) {
                com.kakao.talk.db.model.chatlog.c cVar2 = this.chatLog;
                if ((cVar2 == null || (c2804o0 = cVar2.v) == null || !c2804o0.J()) && (cVar = this.chatLog) != null && J().getLastLogId() == cVar.getId()) {
                    Intrinsics.h(buttonContainer, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.view.component.PlusCountDownLinearLayout");
                    PlusCountDownLinearLayout plusCountDownLinearLayout = (PlusCountDownLinearLayout) buttonContainer;
                    com.kakao.talk.db.model.chatlog.c cVar3 = this.chatLog;
                    plusCountDownLinearLayout.setChatLogId(cVar3 != null ? Long.valueOf(cVar3.getId()) : null);
                    plusCountDownLinearLayout.setMessageId(this.leverageInfo.n());
                    Friend friendI0 = J().i0();
                    plusCountDownLinearLayout.setPfId(friendI0 != null ? Long.valueOf(friendI0.getId()).toString() : null);
                    I0(plusCountDownLinearLayout, buttonListItem);
                }
                M0(buttonContainer, buttonListItem.getLink());
            } else {
                O0(buttonContainer, buttonListItem.getLink());
            }
            z = isHighlightButton;
        }
        if (!button.i()) {
            buttonContainer.setBackgroundResource(z ? 2131235511 : 2131232176);
        }
        P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
    }

    public final Long U() {
        Friend friendI0;
        if (!O3.C(J()) || (friendI0 = J().i0()) == null) {
            return null;
        }
        return Long.valueOf(friendI0.getId());
    }

    public final void U0(C2730t chatRoom, com.kakao.talk.db.model.chatlog.c chatLog, boolean isMineChatLog, Op.c chatMessageType) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(chatMessageType, "chatMessageType");
        this.chatRoom = chatRoom;
        this.chatLog = chatLog;
        this.isMineChatLog = isMineChatLog;
        this.chatMessageType = chatMessageType;
        Z0();
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final Bf.n getRecyclerItem() {
        return this.recyclerItem;
    }

    @JvmOverloads
    public final void V0(final View view, final PlusLink link, final boolean useDefaultLink) {
        if (view != null) {
            view.setOnClickListener(new KLinkify.d(new View.OnClickListener() { // from class: jn.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.kakao.talk.bubble.plusleverage.view.content.n.X0(view, this, link, useDefaultLink, view2);
                }
            }));
        }
        if (view != null) {
            view.setOnLongClickListener(this.onLongClickListener);
        }
    }

    public final List<PlusButtonListItem> W(List<PlusButtonListItem> buttonListItems) {
        ArrayList arrayList = new ArrayList();
        for (PlusButtonListItem plusButtonListItem : buttonListItems) {
            PlusButton button = plusButtonListItem.getButton();
            if (button != null && button.m()) {
                arrayList.add(plusButtonListItem);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public void Y0(View view, String name) {
        if (view != null) {
            view.setTag(u, name);
        }
    }

    public final boolean Z() {
        return C2844b.s(J().y1()) && this.leverageInfo.B();
    }

    public final void Z0() {
        String serviceIcon;
        if (this.leverageInfo.M()) {
            return;
        }
        EnumC1821a enumC1821a = EnumC1821a.LOCK;
        EnumC1821a.Companion companion = EnumC1821a.INSTANCE;
        if (enumC1821a == companion.c(this.leverageInfo) || EnumC1821a.COVER_AGE == companion.c(this.leverageInfo) || EnumC1821a.HIDDEN == companion.c(this.leverageInfo) || EnumC1821a.HIDDEN_APPROVAL == companion.c(this.leverageInfo)) {
            return;
        }
        if (Z()) {
            this.footerType = 1;
            return;
        }
        if (d0()) {
            this.footerType = 3;
            return;
        }
        String serviceName = this.leverageInfo.getServiceName();
        if (serviceName == null || StringsKt__StringsKt.z0(serviceName) || (serviceIcon = this.leverageInfo.getServiceIcon()) == null || StringsKt__StringsKt.z0(serviceIcon)) {
            return;
        }
        if (h0() && y0()) {
            return;
        }
        if (C2844b.s(J().y1())) {
            PlusServiceSetting serviceSetting = this.leverageInfo.getServiceSetting();
            if ((serviceSetting != null ? serviceSetting.getLink() : null) == null) {
                return;
            }
        }
        this.footerType = 2;
    }

    public final boolean a0() {
        return this.leverageInfo.C();
    }

    public final void a1(View.OnLongClickListener onLongClickListener) {
        this.onLongClickListener = onLongClickListener;
    }

    public final boolean b0() {
        return a0() && EnumC1821a.COVER_AGE == EnumC1821a.INSTANCE.c(this.leverageInfo);
    }

    public final void b1(String str) {
        this.pollType = str;
    }

    public final boolean c0() {
        return C2844b.s(J().y1()) && this.leverageInfo.V();
    }

    public final void c1(Bf.n nVar) {
        this.recyclerItem = nVar;
    }

    public final boolean d0() {
        return C2844b.s(J().y1()) && this.leverageInfo.F();
    }

    public final void d1(RelativeLayout buttonContainer, PlusButtonListItem buttonListItem) {
        ImageView imageView = (ImageView) buttonContainer.findViewById(2131364182);
        TextView textView = (TextView) buttonContainer.findViewById(2131367154);
        TextView textView2 = (TextView) buttonContainer.findViewById(2131363190);
        PlusButton button = buttonListItem.getButton();
        if (button != null) {
            yK.e.u(O(), button.getIcon(), imageView, (yK.d) null, 4, (Object) null);
            textView.setText(button.g());
            String strD = button.d();
            if (strD == null || StringsKt__StringsKt.z0(strD)) {
                textView.setSingleLine(false);
                textView.setMaxLines(2);
                if (textView2 != null) {
                    s50.h.e(textView2);
                }
                P40.a aVar = P40.a.a;
                Intrinsics.g(textView);
                P40.a.p(aVar, textView, (String) null, 2, (Object) null);
            } else {
                textView.setSingleLine();
                textView2.setSingleLine();
                s50.h.o(textView2);
                textView2.setText(button.d());
                P40.a aVar2 = P40.a.a;
                Intrinsics.g(textView2);
                P40.a.p(aVar2, textView2, (String) null, 2, (Object) null);
            }
            W0(this, buttonContainer, buttonListItem.getLink(), false, 4, null);
        }
    }

    public final boolean e0() {
        return this.leverageInfo.G();
    }

    public final void e1(String str) {
        Intrinsics.j(str, "<set-?>");
        this.searchKeyword = str;
    }

    public final boolean f0() {
        return this.leverageInfo.H();
    }

    public final void f1(long profileId, Context context) {
        E e2 = E.a;
        i iVar = new i(context);
        Runnable runnable = new Runnable() { // from class: jn.t
            @Override // java.lang.Runnable
            public final void run() {
                com.kakao.talk.bubble.plusleverage.view.content.n.g1(this.C);
            }
        };
        String serviceId = this.leverageInfo.getServiceId();
        if (serviceId == null) {
            serviceId = "";
        }
        E.s(e2, iVar, profileId, runnable, serviceId, Ip.d.CHAT_BUBBLE_MINI, false, (FragmentActivity) null, (Long) null, (Function1) null, 480, (Object) null);
    }

    public boolean g0() {
        return true;
    }

    public boolean h0() {
        return false;
    }

    public final Object h1(View view, PlusButton plusButton, Continuation<? super Unit> continuation) {
        Object objG = ry0.i.g(d0.c(), new j(view, plusButton, null), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final boolean i0() {
        return r0() && !p0();
    }

    public final void i1() {
        if (this.addChannelMutex.h()) {
            a.a.c(this.addChannelMutex, (Object) null, 1, (Object) null);
        }
    }

    public final boolean j0(String url) {
        if (O3.C(J()) || url == null) {
            return false;
        }
        Uri uri = Uri.parse(url);
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        if ((cVar == null || cVar.getReferer() != Op.a.BOT.getValue()) && ((Intrinsics.e("kakaotalk", uri.getScheme()) && Intrinsics.e("leverage", uri.getHost())) || Intrinsics.e("kakaobot", uri.getScheme()))) {
            return true;
        }
        if (Intrinsics.e("kakaoplus", uri.getScheme()) && Intrinsics.e("plusfriend", uri.getHost())) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.i(pathSegments, "getPathSegments(...)");
            if (Intrinsics.e("talk", CollectionsKt.getOrNull(pathSegments, 0))) {
                List<String> pathSegments2 = uri.getPathSegments();
                Intrinsics.i(pathSegments2, "getPathSegments(...)");
                if (Intrinsics.e("chat", CollectionsKt.getOrNull(pathSegments2, 1))) {
                    return true;
                }
                List<String> pathSegments3 = uri.getPathSegments();
                Intrinsics.i(pathSegments3, "getPathSegments(...)");
                if (Intrinsics.e("bot", CollectionsKt.getOrNull(pathSegments3, 1))) {
                    return true;
                }
            } else {
                List<String> pathSegments4 = uri.getPathSegments();
                Intrinsics.i(pathSegments4, "getPathSegments(...)");
                if (Intrinsics.e("chat", CollectionsKt.getOrNull(pathSegments4, 0))) {
                    return true;
                }
            }
        }
        if (Intrinsics.e(C0710j.P, uri.getHost())) {
            List<String> pathSegments5 = uri.getPathSegments();
            Intrinsics.i(pathSegments5, "getPathSegments(...)");
            if (Intrinsics.e("talk", CollectionsKt.getOrNull(pathSegments5, 0))) {
                List<String> pathSegments6 = uri.getPathSegments();
                Intrinsics.i(pathSegments6, "getPathSegments(...)");
                if (Intrinsics.e("bot", CollectionsKt.getOrNull(pathSegments6, 1))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void j1(ViewGroup layout, boolean isBrightBackground) {
        if (layout == null) {
            return;
        }
        if (this.footerType != 1) {
            s50.h.e(layout);
            return;
        }
        s50.h.o(layout);
        int color = isBrightBackground ? D2.b.getColor(this.context, 2131099977) : D2.b.getColor(this.context, 2131099976);
        TextView textView = (TextView) layout.findViewById(2131361951);
        if (textView != null) {
            textView.setTextColor(color);
        }
    }

    public final boolean k0() {
        return this.leverageInfo.K();
    }

    public final void k1(ViewGroup layout, boolean isBrightBackground) {
        String info;
        if (layout == null) {
            return;
        }
        if (this.footerType != 3 || (info = this.leverageInfo.getInfo()) == null || StringsKt__StringsKt.z0(info)) {
            s50.h.e(layout);
            return;
        }
        s50.h.o(layout);
        int color = isBrightBackground ? D2.b.getColor(this.context, 2131099977) : D2.b.getColor(this.context, 2131099976);
        TextView textView = (TextView) layout.findViewById(2131362341);
        textView.setTextColor(color);
        textView.setText(this.leverageInfo.getInfo());
        KLinkify kLinkify = KLinkify.a;
        Intrinsics.g(textView);
        KLinkify.l(kLinkify, textView, (KLinkify.h) null, 2, (Object) null);
        textView.setLinkTextColor(textView.getCurrentTextColor());
    }

    public final boolean l0() {
        return k0() && EnumC1821a.LOCK == EnumC1821a.INSTANCE.c(this.leverageInfo);
    }

    public final boolean l1(ViewGroup buttonContainer, List<PlusButtonListItem> buttonListItems, int buttonType) {
        Intrinsics.j(buttonContainer, "buttonContainer");
        if (buttonListItems == null) {
            S0(this, buttonContainer, false, 2, null);
            return false;
        }
        List<PlusButtonListItem> listL = L(buttonListItems);
        int size = listL.size() <= 5 ? listL.size() : 5;
        List<PlusButtonListItem> listW = W(listL);
        int size2 = listW.size();
        boolean z = size == size2;
        if (buttonType == 0 && size2 > 0 && !z) {
            View childAt = buttonContainer.getChildAt(0);
            if ((childAt != null ? ((LinearLayout) childAt).getChildCount() : 0) + (buttonContainer.getChildCount() - 1) != size) {
                S0(this, buttonContainer, false, 2, null);
                return false;
            }
        } else if (buttonContainer.getChildCount() != size) {
            S0(this, buttonContainer, false, 2, null);
            return false;
        }
        if (buttonType != 0 || size2 <= 0) {
            for (int i2 = 0; i2 < size; i2++) {
                PlusButtonListItem plusButtonListItem = listL.get(i2);
                m1(plusButtonListItem, buttonContainer.getChildAt(i2), i2);
                PlusButton button = plusButtonListItem.getButton();
                if (button == null || !button.m()) {
                    View childAt2 = buttonContainer.getChildAt(i2);
                    Intrinsics.h(childAt2, "null cannot be cast to non-null type android.widget.LinearLayout");
                    LinearLayout linearLayout = (LinearLayout) childAt2;
                    PlusButton button2 = plusButtonListItem.getButton();
                    T0(linearLayout, plusButtonListItem, button2 != null ? Intrinsics.e(button2.getHighlight(), Boolean.TRUE) : false);
                } else {
                    View childAt3 = buttonContainer.getChildAt(i2);
                    Intrinsics.h(childAt3, "null cannot be cast to non-null type android.widget.RelativeLayout");
                    d1((RelativeLayout) childAt3, plusButtonListItem);
                }
            }
        } else {
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                PlusButtonListItem plusButtonListItem2 = listL.get(i4);
                PlusButton button3 = plusButtonListItem2.getButton();
                if (button3 == null || !button3.m()) {
                    View childAt4 = buttonContainer.getChildAt(0);
                    Intrinsics.h(childAt4, "null cannot be cast to non-null type android.widget.LinearLayout");
                    int i5 = i3 + 1;
                    View childAt5 = ((LinearLayout) childAt4).getChildAt(i3);
                    Intrinsics.h(childAt5, "null cannot be cast to non-null type android.widget.LinearLayout");
                    LinearLayout linearLayout2 = (LinearLayout) childAt5;
                    PlusButton button4 = plusButtonListItem2.getButton();
                    T0(linearLayout2, plusButtonListItem2, button4 != null ? Intrinsics.e(button4.getHighlight(), Boolean.TRUE) : false);
                    i3 = i5;
                } else {
                    int iIndexOf = listW.indexOf(plusButtonListItem2);
                    if (!z) {
                        iIndexOf++;
                    }
                    View childAt6 = buttonContainer.getChildAt(iIndexOf);
                    Intrinsics.h(childAt6, "null cannot be cast to non-null type android.widget.RelativeLayout");
                    d1((RelativeLayout) childAt6, plusButtonListItem2);
                }
            }
        }
        return size > 0;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final boolean getIsMineChatLog() {
        return this.isMineChatLog;
    }

    public final void m1(PlusButtonListItem button, View view, int index) {
        String strB;
        if (z0()) {
            C1582d.a clickPos = button.getClickPos();
            if (clickPos == null) {
                clickPos = C1582d.a.ButtonListItem;
            }
            String strValue = clickPos.value(index + 1);
            PlusButton button2 = button.getButton();
            if (button2 == null || (strB = button2.b()) == null) {
                strB = "";
            }
            Y0(view, strValue + strB);
        }
    }

    public final boolean n0() {
        C2804o0 c2804o0;
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        return (cVar == null || (c2804o0 = cVar.v) == null || !c2804o0.J()) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void n1(ViewGroup layout) throws NoWhenBranchMatchedException {
        Intrinsics.j(layout, "layout");
        if (this.footerType != 2) {
            return;
        }
        o1(layout);
    }

    public final boolean o0() {
        return Intrinsics.e("plusfriend_direct", this.leverageInfo.getServiceId());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void o1(ViewGroup layout) throws NoWhenBranchMatchedException {
        TextView textView;
        ProfileView profileViewFindViewById;
        TextView textView2;
        View viewFindViewById;
        View viewFindViewById2 = layout.findViewById(2131366480);
        if (viewFindViewById2 == null || (textView = (TextView) layout.findViewById(2131366485)) == null || (profileViewFindViewById = layout.findViewById(2131366483)) == null || (textView2 = (TextView) layout.findViewById(2131366486)) == null || (viewFindViewById = layout.findViewById(2131366484)) == null) {
            return;
        }
        Y0(viewFindViewById2, C1582d.a.ServiceName.getValue());
        W0(this, viewFindViewById2, null, false, 4, null);
        textView.setText(this.leverageInfo.getServiceName());
        viewFindViewById2.setContentDescription(this.leverageInfo.getServiceName());
        P40.a.p(P40.a.a, viewFindViewById2, (String) null, 2, (Object) null);
        String serviceIcon = this.leverageInfo.getServiceIcon();
        if (serviceIcon != null && !StringsKt__StringsKt.z0(serviceIcon)) {
            profileViewFindViewById.load(this.leverageInfo.getServiceIcon());
        }
        profileViewFindViewById.setDefaultProfileColor(2131101896);
        PlusServiceSetting serviceSetting = this.leverageInfo.getServiceSetting();
        PlusLink serviceLink = this.leverageInfo.getServiceLink();
        if ((serviceSetting != null ? serviceSetting.getLink() : null) == null) {
            if (serviceLink == null || !serviceLink.isValid()) {
                return;
            }
            viewFindViewById.setVisibility(h0() ? 8 : 0);
            s50.h.e(textView2);
            if (viewFindViewById.getVisibility() == 0) {
                W0(this, viewFindViewById2, serviceLink, false, 4, null);
                return;
            }
            return;
        }
        s50.h.e(viewFindViewById);
        b.h hVarA = b.h.Companion.a(serviceSetting.getSenderReceiver());
        if (h0()) {
            s50.h.e(textView2);
        } else {
            int i2 = b.a[hVarA.ordinal()];
            if (i2 == 1) {
                s50.h.o(textView2);
            } else if (i2 == 2) {
                textView2.setVisibility(this.isMineChatLog ? 0 : 8);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                textView2.setVisibility(this.isMineChatLog ? 8 : 0);
            }
        }
        if (textView2.getVisibility() == 0) {
            if (serviceLink != null && serviceLink.isValid()) {
                W0(this, viewFindViewById2, serviceLink, false, 4, null);
            }
            Y0(textView2, C1582d.a.SST.getValue());
            V0(textView2, serviceSetting.getLink(), false);
        }
    }

    public final boolean p0() {
        return r0() && this.leverageInfo.Q();
    }

    public abstract void p1(ViewGroup layout);

    public final boolean q0() {
        return Intrinsics.e(this.leverageInfo.getTest(), Boolean.TRUE);
    }

    public final boolean r0() {
        return C2844b.s(J().y1()) && this.leverageInfo.V();
    }

    public final boolean s0() {
        return c0() && this.leverageInfo.U();
    }

    public final boolean t0(String jumpUrl, boolean isExternalUrl) {
        if (jumpUrl == null || jumpUrl.length() == 0) {
            return false;
        }
        if (Bh.f.R.a(jumpUrl)) {
            Tp.a.a.b(new C1938i(28, jumpUrl));
            return true;
        }
        if (!isExternalUrl) {
            return Dr.c.a(Uri.parse(jumpUrl), this.context, wm.a.a.c("talk_chatroom_msg"), true, new a.C0014a(BizInAppBrowserActivity.V1.c(this.context, jumpUrl)));
        }
        this.context.startActivity(Dr.c.m(Uri.parse(jumpUrl)));
        return true;
    }

    public final Object u0(Continuation<? super Friend> continuation) {
        return ry0.i.g(d0.b(), new e(null), continuation);
    }

    public final void v(long profileId, Context context) {
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        ry0.i.d(V1.a(), (CoroutineContext) null, (O) null, new c(context, profileId, w.n(new Pair[]{TuplesKt.a("sid", this.leverageInfo.getServiceId()), TuplesKt.a("did", this.leverageInfo.getDocId()), TuplesKt.a("sdid", this.leverageInfo.getSubDocId()), TuplesKt.a("tdid", this.leverageInfo.getTagDocId()), TuplesKt.a("clientMsgId", String.valueOf(cVar != null ? cVar.getId() : 0L))}), this, null), 3, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v0(android.content.Context r10, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.Friend> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.kakao.talk.bubble.plusleverage.view.content.n.f
            if (r0 == 0) goto L13
            r0 = r11
            com.kakao.talk.bubble.plusleverage.view.content.n$f r0 = (com.kakao.talk.bubble.plusleverage.view.content.n.f) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.bubble.plusleverage.view.content.n$f r0 = new com.kakao.talk.bubble.plusleverage.view.content.n$f
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r9 = r0.C
            r10 = r9
            android.content.Context r10 = (android.content.Context) r10
            kotlin.ResultKt.b(r11)
        L2d:
            r4 = r10
            goto L45
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.b(r11)
            r0.C = r10
            r0.F = r3
            java.lang.Object r11 = r9.u0(r0)
            if (r11 != r1) goto L2d
            return r1
        L45:
            com.kakao.talk.db.model.Friend r11 = (com.kakao.talk.db.model.Friend) r11
            r9 = 0
            if (r11 != 0) goto L57
            r7 = 10
            r8 = 0
            r2 = 2132019104(0x7f1407a0, float:1.9676533E38)
            r3 = 0
            r5 = 0
            ry0.C3093Z.g(r2, r3, r4, r5, r7, r8)
            return r9
        L57:
            boolean r10 = r11.E0()
            if (r10 == 0) goto L6c
            com.kakao.talk.widget.dialog.ErrorAlertDialogHelper$Builder r10 = com.kakao.talk.widget.dialog.ErrorAlertDialogHelper.builderWithAppContext()
            r11 = 2132026167(0x7f142337, float:1.9690859E38)
            com.kakao.talk.widget.dialog.ErrorAlertDialogHelper$Builder r10 = r10.setMessage(r11)
            r10.show()
            return r9
        L6c:
            boolean r10 = r11.M0()
            if (r10 == 0) goto L7f
            r7 = 10
            r8 = 0
            r2 = 2132019105(0x7f1407a1, float:1.9676535E38)
            r3 = 0
            r5 = 0
            ry0.C3093Z.g(r2, r3, r4, r5, r7, r8)
            return r9
        L7f:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.view.content.n.v0(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w(ViewGroup buttonContainer, List<PlusButtonListItem> buttonListItems, int buttonType) {
        String strB;
        String strB2;
        String strB3;
        Intrinsics.j(buttonContainer, "buttonContainer");
        if (buttonListItems == null) {
            S0(this, buttonContainer, false, 2, null);
            return false;
        }
        List<PlusButtonListItem> listL = L(buttonListItems);
        int size = listL.size() <= 5 ? listL.size() : 5;
        int size2 = W(listL).size();
        int i2 = 1;
        boolean z = size == size2;
        if ((buttonType == 0 && size - size2 >= 3) || listL.isEmpty()) {
            S0(this, buttonContainer, false, 2, null);
            return false;
        }
        if (buttonContainer instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) buttonContainer;
            linearLayout.setGravity(17);
            linearLayout.setOrientation((buttonType == 0 && size2 == 0) ? 0 : 1);
        }
        if (size > 0) {
            buttonContainer.removeAllViews();
        }
        if (buttonType != 0 || size2 <= 0) {
            int i3 = 0;
            while (i3 < size) {
                PlusButtonListItem plusButtonListItem = listL.get(i3);
                View viewF = F(buttonContainer, buttonType, plusButtonListItem);
                C1582d.a clickPos = plusButtonListItem.getClickPos();
                if (clickPos == null) {
                    clickPos = C1582d.a.ButtonListItem;
                }
                int i4 = i3 + 1;
                String strValue = clickPos.value(i4);
                PlusButton button = plusButtonListItem.getButton();
                if (button == null || (strB = button.b()) == null) {
                    strB = "";
                }
                Y0(viewF, strValue + strB);
                buttonContainer.addView(viewF);
                int i5 = 1;
                if (size > 1) {
                    if (i3 < size - 1) {
                        ViewGroup.LayoutParams layoutParams = viewF.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (buttonType == 0) {
                            marginLayoutParams.setMarginEnd(wx0.b.e(4 * Resources.getSystem().getDisplayMetrics().density));
                            marginLayoutParams.bottomMargin = 0;
                        } else {
                            marginLayoutParams.setMarginEnd(0);
                            marginLayoutParams.bottomMargin = wx0.b.e(4 * Resources.getSystem().getDisplayMetrics().density);
                        }
                        viewF.setLayoutParams(marginLayoutParams);
                    }
                    PlusButton button2 = plusButtonListItem.getButton();
                    if (button2 != null && button2.m() && i3 > 0) {
                        ViewGroup.LayoutParams layoutParams2 = viewF.getLayoutParams();
                        if (layoutParams2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.topMargin = wx0.b.e(7 * Resources.getSystem().getDisplayMetrics().density);
                        viewF.setLayoutParams(marginLayoutParams2);
                    }
                    i5 = 1;
                }
                if (size == i5) {
                    ViewGroup.LayoutParams layoutParams3 = viewF.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.setMarginEnd(0);
                    marginLayoutParams3.setMarginStart(0);
                    viewF.setLayoutParams(marginLayoutParams3);
                }
                i3 = i4;
            }
            return true;
        }
        LinearLayout linearLayout2 = new LinearLayout(this.context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        if (!z) {
            buttonContainer.addView(linearLayout2);
            ViewGroup.LayoutParams layoutParams4 = linearLayout2.getLayoutParams();
            if (layoutParams4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
            marginLayoutParams4.setMarginEnd(0);
            marginLayoutParams4.bottomMargin = wx0.b.e(4 * Resources.getSystem().getDisplayMetrics().density);
            linearLayout2.setLayoutParams(marginLayoutParams4);
        }
        int i6 = 0;
        while (i6 < size) {
            PlusButtonListItem plusButtonListItem2 = listL.get(i6);
            PlusButton button3 = plusButtonListItem2.getButton();
            if (button3 == null || button3.m()) {
                View viewF2 = F(buttonContainer, buttonType, plusButtonListItem2);
                C1582d.a clickPos2 = plusButtonListItem2.getClickPos();
                if (clickPos2 == null) {
                    clickPos2 = C1582d.a.ButtonListItem;
                }
                String strValue2 = clickPos2.value(i6 + 1);
                PlusButton button4 = plusButtonListItem2.getButton();
                if (button4 == null || (strB2 = button4.b()) == null) {
                    strB2 = "";
                }
                Y0(viewF2, strValue2 + strB2);
                buttonContainer.addView(viewF2);
                int iIndexOf = W(listL).indexOf(plusButtonListItem2);
                int i7 = 1;
                if (size2 > 1) {
                    if (iIndexOf < size2 - 1) {
                        ViewGroup.LayoutParams layoutParams5 = viewF2.getLayoutParams();
                        if (layoutParams5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                        marginLayoutParams5.setMarginEnd(0);
                        marginLayoutParams5.bottomMargin = wx0.b.e(4 * Resources.getSystem().getDisplayMetrics().density);
                        viewF2.setLayoutParams(marginLayoutParams5);
                    }
                    if (!z || iIndexOf > 0) {
                        ViewGroup.LayoutParams layoutParams6 = viewF2.getLayoutParams();
                        if (layoutParams6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6;
                        marginLayoutParams6.topMargin = wx0.b.e(7 * Resources.getSystem().getDisplayMetrics().density);
                        viewF2.setLayoutParams(marginLayoutParams6);
                    }
                    i7 = 1;
                }
                if (size2 != i7) {
                    continue;
                } else {
                    ViewGroup.LayoutParams layoutParams7 = viewF2.getLayoutParams();
                    if (layoutParams7 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams7;
                    if (!z) {
                        marginLayoutParams7.topMargin = wx0.b.e(7 * Resources.getSystem().getDisplayMetrics().density);
                    }
                    marginLayoutParams7.setMarginEnd(0);
                    marginLayoutParams7.setMarginStart(0);
                    viewF2.setLayoutParams(marginLayoutParams7);
                }
            } else {
                View viewF3 = F(linearLayout2, buttonType, plusButtonListItem2);
                C1582d.a clickPos3 = plusButtonListItem2.getClickPos();
                if (clickPos3 == null) {
                    clickPos3 = C1582d.a.ButtonListItem;
                }
                String strValue3 = clickPos3.value(i6 + 1);
                PlusButton button5 = plusButtonListItem2.getButton();
                if (button5 == null || (strB3 = button5.b()) == null) {
                    strB3 = "";
                }
                Y0(viewF3, strValue3 + strB3);
                linearLayout2.addView(viewF3);
                if (size > i2 && i6 < (size - size2) - i2) {
                    ViewGroup.LayoutParams layoutParams8 = viewF3.getLayoutParams();
                    if (layoutParams8 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams8;
                    marginLayoutParams8.setMarginEnd(wx0.b.e(4 * Resources.getSystem().getDisplayMetrics().density));
                    marginLayoutParams8.bottomMargin = 0;
                    viewF3.setLayoutParams(marginLayoutParams8);
                }
                if (size != i2) {
                    continue;
                } else {
                    ViewGroup.LayoutParams layoutParams9 = viewF3.getLayoutParams();
                    if (layoutParams9 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams9 = (ViewGroup.MarginLayoutParams) layoutParams9;
                    marginLayoutParams9.setMarginEnd(0);
                    marginLayoutParams9.setMarginStart(0);
                    viewF3.setLayoutParams(marginLayoutParams9);
                }
            }
            i6++;
            i2 = 1;
        }
        return i2;
    }

    public final void w0(ImageView view, PlusThumbnail thumbnail, final ImageView.ScaleType scaleType) {
        Intrinsics.j(view, "view");
        Intrinsics.j(thumbnail, "thumbnail");
        Intrinsics.j(scaleType, "scaleType");
        if (thumbnail.g()) {
            String thumbnailUrl = thumbnail.getThumbnailUrl();
            if (thumbnailUrl == null) {
                view.setImageDrawable(new ColorDrawable(D2.b.getColor(this.context, 2131099885)));
                return;
            } else {
                hC.a.i(hC.a.a, view, Uri.parse(thumbnailUrl), -1, (Integer) null, (String) null, (Size) null, 0, false, (Function1) null, (Function0) null, (Function1) null, 2040, (Object) null);
                return;
            }
        }
        h.a aVar = new h.a(thumbnail.getThumbnailUrl());
        int width = thumbnail.getWidth();
        int height = thumbnail.getHeight();
        if (3840000 < width * height * L00.m.c(this.bitmapConfig)) {
            width /= 2;
            height /= 2;
        }
        aVar.u(width);
        aVar.s(height);
        aVar.y(10485760);
        com.kakao.talk.imagekiller.h hVar = this.imageHttpWorker;
        hVar.z(2131231856);
        hVar.p(aVar, view, new j.g() { // from class: jn.v
            public final void b0(ImageView imageView, boolean z, Object obj) {
                com.kakao.talk.bubble.plusleverage.view.content.n.x0(this.C, scaleType, imageView, z, (h.a) obj);
            }
        });
    }

    public void x(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (this.footerType != 2) {
            return;
        }
        layout.addView(this.inflater.inflate(2131558928, layout, false));
    }

    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), (int) (11 * Resources.getSystem().getDisplayMetrics().density));
    }

    public final boolean y0() {
        return !C2534m.f(this.leverageInfo);
    }

    public void z(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
    }

    public boolean z0() {
        return false;
    }
}
