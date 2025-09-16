package com.urway.careership_android.HomeAuxiliries;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.appbroker.roundedimageview.RoundedImageView;
import com.bumptech.glide.Glide;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.squareup.picasso.Picasso;
import com.urway.careership_android.AppConfig;
import com.urway.careership_android.ChatAuxiliries.ChatListRecyAdapter;
import com.urway.careership_android.ChatAuxiliries.DModelChatList;
import com.urway.careership_android.ChatAuxiliries.WebServices.Chat_WebHit_GET_chatHomePage;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blog_WebHit_Post_addBlogComment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blog_WebHit_Post_addBlogCommentVoting;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blog_WebHit_Post_addBlogFavourite;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blog_WebHit_Post_addBlogVoting;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blog_WebHit_Post_deleteBlogComment;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blog_WebHit_Post_deleteBlogCommentVoting;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blogs_WebHit_GET_viewAllBlogs;
import com.urway.careership_android.HomeAuxiliries.WebServices.Blogs_WebHit_GET_viewAllComments;
import com.urway.careership_android.LiveFeeds.ChatFragment;
import com.urway.careership_android.LiveFeeds.UserProfileFragment;
import com.urway.careership_android.R;
import com.urway.careership_android.Utils.AppConstt;
import com.urway.careership_android.Utils.CircleImageView;
import com.urway.careership_android.Utils.CustomToast;
import com.urway.careership_android.Utils.FileUtil;
import com.urway.careership_android.Utils.IAdapterCallback;
import com.urway.careership_android.Utils.IBadgeUpdateListener;
import com.urway.careership_android.Utils.IWebCallback;

import java.util.ArrayList;

public class BlogDetailsFragment extends Fragment {
    TextView txvNoData;
    TextView txvHeader;
    RelativeLayout rlBack;
    RelativeLayout rlBookmark;
    EditText edtComment, edtCommentPanel;
    Button btnSend, btnSendPanel;
    ImageView imvBookmark, imvUpvote, imvDownvote;
    RoundedImageView imvUser;
    LinearLayout llBlogUpvot, llBlogDownvote;
    CircleImageView imvUserImage, imvUserImagePanel;

    RoundedImageView imvBlog;
    TextView txvTitle, txvDescription, txvBlogUpvote, txvBlogDownvote, txvBlogUpvoteCount, txvBlogDownvoteCount, txvDeleteAll;
    View viewBlogUpvote, viewBlogDownvote;

    LinearLayout llSeeAllComments;
    RecyclerView rcvChatList, rcvChatListPanel;
    ArrayList<DModelChatList> listData;
    ArrayList<DModel_Comments> listComments;
    ArrayList<DModel_Comments> listCommentsPanel;
    ChatListRecyAdapter adapter;
    IBadgeUpdateListener iBadgeUpdateListener;
    SlidingUpPanelLayout slidingUpPanelLayout;

    String strBlogId = "";
    boolean isBlogUpvoted = false;
    boolean isBlogDownVoted = false;
    boolean isBlogBookmarked = false;

    CommentsRecyAdapter commentsRecyAdapter, adapter2;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View frg = inflater.inflate(R.layout.fragment_bolg_detail, container, false);
        init();
        bindHeader(frg);
        bindViews(frg);

        if(AppConfig.getInstance().mUser.isAdmin.equalsIgnoreCase("true") ||
                AppConfig.getInstance().mUser.isAdmin.equalsIgnoreCase("1")){
            txvDeleteAll.setVisibility(View.VISIBLE);
        }else {
            txvDeleteAll.setVisibility(View.GONE);
        }

        requestGetUsers(strBlogId);

        return frg;
    }

    void init() {
        iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();

        iBadgeUpdateListener.setBottomTabVisiblity(View.GONE);

        listData = new ArrayList<>();
        listComments = new ArrayList<>();
        listCommentsPanel = new ArrayList<>();

        Bundle bundle = this.getArguments();
        if (bundle != null) {
            strBlogId = bundle.getString("key_blog_id", "");
        }

    }

    void bindHeader(View frg) {
        txvHeader = frg.findViewById(R.id.header_txv_header_text);
        rlBack = frg.findViewById(R.id.header_rl_back);
        rlBookmark = frg.findViewById(R.id.header_rl_right_button);
        imvBookmark = frg.findViewById(R.id.header_imv_bookmark);

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }


    void bindViews(View frg) {

        txvTitle = frg.findViewById(R.id.frg_blog_detail_txv_title);
        txvDescription = frg.findViewById(R.id.frg_blog_detail_txv_description);
        imvBlog = frg.findViewById(R.id.frg_blog_detail_imv_image);
        llBlogUpvot = frg.findViewById(R.id.frg_blog_detail_ll_blog_upvote);
        llBlogDownvote = frg.findViewById(R.id.frg_blog_detail_ll_blog_downvote);
        txvBlogUpvote = frg.findViewById(R.id.frg_blog_detail_txv_blog_upvote);
        txvBlogDownvote = frg.findViewById(R.id.frg_blog_detail_txv_blog_downvote);
        txvBlogUpvoteCount = frg.findViewById(R.id.frg_blog_detail_txv_count_blog_upvote);
        txvBlogDownvoteCount = frg.findViewById(R.id.frg_blog_detail_txv_count_blog_downvote);
        viewBlogUpvote = frg.findViewById(R.id.frg_blog_detail_view_blog_upvote);
        viewBlogDownvote = frg.findViewById(R.id.frg_blog_detail_view_blog_downvote);
        imvUpvote = frg.findViewById(R.id.frg_blog_detail_imv_blog_upvote);
        imvDownvote = frg.findViewById(R.id.frg_blog_detail_imv_blog_downvote);
        edtComment = frg.findViewById(R.id.frg_chat_edt_msg);
        edtCommentPanel = frg.findViewById(R.id.frg_chat_edt_panel_msg);
        btnSend = frg.findViewById(R.id.frg_chat_btn_send);
        btnSendPanel = frg.findViewById(R.id.frg_chat_btn_panel_send);
        slidingUpPanelLayout = frg.findViewById(R.id.sliding_layout);
        llSeeAllComments = frg.findViewById(R.id.frg_blog_details_txv_view_all_comments);
        imvUserImage = frg.findViewById(R.id.frg_chat_imv_attachment);
        imvUserImagePanel = frg.findViewById(R.id.frg_chat_imv_panel_attachment);
        txvDeleteAll = frg.findViewById(R.id.frg_blogdetail_txv_deleteAll);

        rcvChatList = frg.findViewById(R.id.frg_blog_detail_rcv_comments);
        rcvChatListPanel = frg.findViewById(R.id.frg_blog_detail_rcv_panel_comments);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);

        rcvChatList.setLayoutManager(linearLayoutManager);

        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);

        rcvChatListPanel.setLayoutManager(linearLayoutManager2);

        if (AppConfig.getInstance().mUser.Image != null &&
                AppConfig.getInstance().mUser.Image.length() > 0) {
           /* Picasso.get()
                    .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage()+AppConfig.getInstance().mUser.Image))
                    .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage()+AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.ic_user_placholder)
                    .into(imvUserImage);*/
            Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + AppConfig.getInstance().mUser.Image))
                    .placeholder(R.drawable.ic_user_placholder).into(imvUserImage);

        }


        //set initial values for blog voting
        performInitialVoting();

        llSeeAllComments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);

            }
        });

        txvDeleteAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(listComments.size()>0){

                    new AlertDialog.Builder(requireContext())
                            .setTitle("Confirmation")
                            .setMessage("Are you sure you want to delete all of your comments?")

                            // Specifying a listener allows you to take an action before dismissing the dialog.
                            // The dialog is automatically dismissed when a dialog button is clicked.
                            .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {

                                    StringBuilder idString = new StringBuilder();

                                    for (int i = 0; i < listComments.size(); i++) {

                                        if (idString.length() > 0) {
                                            idString.append(",");  // Add a comma before appending the next ID
                                        }
                                        idString.append(listComments.get(i).getId());
                                    }

                                    System.out.println("Comma-separated IDs: " + idString.toString());


                                    requestDeleteComment(idString.toString());
                                }
                            })

                            // A null listener allows the button to dismiss the dialog and take no further action.
                            .setNegativeButton(android.R.string.cancel, null)
                            .setIconAttribute(android.R.attr.alertDialogIcon)
                            .show();
                }


            }
        });


        llBlogUpvot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!isBlogUpvoted) {

                    performUpvoting();

                    requestAddBlogVoting("upvoted");
                }

            }
        });


        llBlogDownvote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (isBlogUpvoted) {
                    performDownVoting();
                    requestAddBlogVoting("downvoted");
                }

            }
        });

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtComment.getText().toString().length() > 0) {
                    requestAddComment(edtComment.getText().toString());
                    edtComment.setText("");
                }
            }
        });

        btnSendPanel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtCommentPanel.getText().toString().length() > 0) {
                    requestAddComment(edtCommentPanel.getText().toString());
                    edtCommentPanel.setText("");
                }
            }
        });

        imvBookmark.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isBlogBookmarked) {
                    requestAddBookmark();
                }

            }
        });


        slidingUpPanelLayout.addPanelSlideListener(new SlidingUpPanelLayout.PanelSlideListener() {
            @Override
            public void onPanelSlide(View panel, float slideOffset) {

            }

            @Override
            public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
                if (newState.toString().equals("EXPANDED")) {
                } else {

                }
            }
        });

    }

    void performInitialVoting() {

        llBlogUpvot.setBackgroundResource(R.drawable.shp_bg_rounded_blue_border_mini);
        imvUpvote.setColorFilter(ContextCompat.getColor(getActivity(), R.color.blue), android.graphics.PorterDuff.Mode.MULTIPLY);
        txvBlogUpvote.setText("Upvote");
        txvBlogUpvote.setTextColor(getActivity().getResources().getColor(R.color.thm_blue));
        viewBlogUpvote.setBackgroundColor(getActivity().getResources().getColor(R.color.thm_blue));
        txvBlogUpvoteCount.setTextColor(getActivity().getResources().getColor(R.color.thm_blue));

        llBlogDownvote.setBackgroundResource(R.drawable.shp_bg_rounded_blue_border_mini);
//                    imvDownvote.setColorFilter(ContextCompat.getColor(getActivity(), R.color.blue), android.graphics.PorterDuff.Mode.MULTIPLY);
        imvDownvote.setImageResource(R.drawable.ic_downvote_blue);
        txvBlogDownvote.setText("Downvote");
        txvBlogDownvote.setTextColor(getActivity().getResources().getColor(R.color.thm_blue));
        viewBlogDownvote.setBackgroundColor(getActivity().getResources().getColor(R.color.thm_blue));
        txvBlogDownvoteCount.setTextColor(getActivity().getResources().getColor(R.color.thm_blue));

    }

    void performUpvoting() {
        isBlogUpvoted = true;
        llBlogUpvot.setBackgroundResource(R.drawable.shp_rect_rounded_blue_medium);
        imvUpvote.setColorFilter(ContextCompat.getColor(getActivity(), R.color.white), android.graphics.PorterDuff.Mode.MULTIPLY);
        txvBlogUpvote.setText("Upvoted");
        txvBlogUpvote.setTextColor(getActivity().getResources().getColor(R.color.white));
        viewBlogUpvote.setBackgroundColor(getActivity().getResources().getColor(R.color.white));
        txvBlogUpvoteCount.setTextColor(getActivity().getResources().getColor(R.color.white));


        llBlogDownvote.setBackgroundResource(R.drawable.shp_bg_rounded_blue_border_mini);
//                    imvDownvote.setColorFilter(ContextCompat.getColor(getActivity(), R.color.blue), android.graphics.PorterDuff.Mode.MULTIPLY);
        imvDownvote.setImageResource(R.drawable.ic_downvote_blue);
        txvBlogDownvote.setText("Downvote");
        txvBlogDownvote.setTextColor(getActivity().getResources().getColor(R.color.thm_blue));
        viewBlogDownvote.setBackgroundColor(getActivity().getResources().getColor(R.color.thm_blue));
        txvBlogDownvoteCount.setTextColor(getActivity().getResources().getColor(R.color.thm_blue));


    }

    void performDownVoting() {
        isBlogUpvoted = false;
        llBlogUpvot.setBackgroundResource(R.drawable.shp_bg_rounded_blue_border_mini);
        imvUpvote.setColorFilter(ContextCompat.getColor(getActivity(), R.color.blue), android.graphics.PorterDuff.Mode.MULTIPLY);
        txvBlogUpvote.setText("Upvote");
        txvBlogUpvote.setTextColor(getActivity().getResources().getColor(R.color.thm_blue));
        viewBlogUpvote.setBackgroundColor(getActivity().getResources().getColor(R.color.thm_blue));
        txvBlogUpvoteCount.setTextColor(getActivity().getResources().getColor(R.color.thm_blue));


        llBlogDownvote.setBackgroundResource(R.drawable.shp_rect_rounded_blue_medium);
//                    imvDownvote.setColorFilter(ContextCompat.getColor(getActivity(), R.color.white), android.graphics.PorterDuff.Mode.MULTIPLY);
        imvDownvote.setImageResource(R.drawable.ic_arrow_down_white);
        txvBlogDownvote.setText("Downvoted");
        txvBlogDownvote.setTextColor(getActivity().getResources().getColor(R.color.white));
        viewBlogDownvote.setBackgroundColor(getActivity().getResources().getColor(R.color.white));
        txvBlogDownvoteCount.setTextColor(getActivity().getResources().getColor(R.color.white));

    }

    public Dialog progressDialog;

    private void showProgDialog() {
        progressDialog = new Dialog(getActivity(), R.style.AppTheme);
        progressDialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        progressDialog.setContentView(R.layout.dialog_progress);
        progressDialog.setCancelable(false);
        progressDialog.show();
    }

    public void dismissProgDialog() {
        if (progressDialog != null)
            progressDialog.dismiss();
    }

    public void requestAddBlogVoting(String type) {
        showProgDialog();
        Blog_WebHit_Post_addBlogVoting blogsWebHitGetViewAllBlogs = new Blog_WebHit_Post_addBlogVoting();
        blogsWebHitGetViewAllBlogs.addBlogVoting(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddBlogVotingResults(isSuccess, strMsg, type);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddBlogVotingResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()), type);
            }
        }, strBlogId, type);
    }

    void showAddBlogVotingResults(boolean isSuccess, String strMsg, String _type) {
        dismissProgDialog();
        if (isSuccess) {

            if (Blog_WebHit_Post_addBlogVoting.responseObject != null &&
                    Blog_WebHit_Post_addBlogVoting.responseObject.getData() != null) {

                requestGetUsers(strBlogId);

            }

        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    public void requestAddCommentVoting(String commendId) {
        showProgDialog();
        Blog_WebHit_Post_addBlogCommentVoting blogsWebHitGetViewAllBlogs = new Blog_WebHit_Post_addBlogCommentVoting();
        blogsWebHitGetViewAllBlogs.addBlogVoting(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showBlogCommentVotingResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showBlogCommentVotingResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, commendId);
    }

    void showBlogCommentVotingResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Blog_WebHit_Post_addBlogCommentVoting.responseObject != null) {

                requestGetUsers(strBlogId);
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestDeleteCommentVoting(String commendId) {
        showProgDialog();
        Blog_WebHit_Post_deleteBlogCommentVoting blogsWebHitGetViewAllBlogs = new Blog_WebHit_Post_deleteBlogCommentVoting();
        blogsWebHitGetViewAllBlogs.deleteBlogCommentVoting(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showDeleteBlogCommentVotingResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showDeleteBlogCommentVotingResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, commendId);
    }

    void showDeleteBlogCommentVotingResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Blog_WebHit_Post_deleteBlogCommentVoting.responseObject != null) {

                requestGetUsers(strBlogId);
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestAddBookmark() {
        showProgDialog();
        Blog_WebHit_Post_addBlogFavourite blogsWebHitGetViewAllBlogs = new Blog_WebHit_Post_addBlogFavourite();
        blogsWebHitGetViewAllBlogs.addBookmark(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddBookmarkResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddBookmarkResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, strBlogId);
    }

    void showAddBookmarkResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Blog_WebHit_Post_addBlogFavourite.responseObject != null) {

                imvBookmark.setImageResource(R.drawable.ic_bookmarked);
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }

    public void requestAddComment(String comment) {
        showProgDialog();
        Blog_WebHit_Post_addBlogComment blogsWebHitGetViewAllBlogs = new Blog_WebHit_Post_addBlogComment();
        blogsWebHitGetViewAllBlogs.addComment(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showAddCommentResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showAddCommentResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, strBlogId, comment);
    }

    void showAddCommentResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Blog_WebHit_Post_addBlogComment.responseObject != null) {

                requestGetUsers(strBlogId);
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    public void requestDeleteComment(String ids) {
        showProgDialog();
        Blog_WebHit_Post_deleteBlogComment blogWebHitPostDeleteBlogComment = new Blog_WebHit_Post_deleteBlogComment();
        blogWebHitPostDeleteBlogComment.deleteComments(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showDeleteCommentResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showDeleteCommentResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, ids);
    }

    void showDeleteCommentResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {

            if (Blog_WebHit_Post_addBlogComment.responseObject != null) {

                requestAllComments();
            }
        } else {
            CustomToast.showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    public void requestGetUsers(String _id) {
        showProgDialog();
        Blogs_WebHit_GET_viewAllBlogs blogsWebHitGetViewAllBlogs = new Blogs_WebHit_GET_viewAllBlogs();
        blogsWebHitGetViewAllBlogs.getViewBlogs(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showViewBlogResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showViewBlogResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, _id);
    }

    void showViewBlogResults(boolean isSuccess, String strMsg) {
        dismissProgDialog();
        if (isSuccess) {
            if (Blogs_WebHit_GET_viewAllBlogs.responseObject != null &&
                    Blogs_WebHit_GET_viewAllBlogs.responseObject.getData() != null &&
                    Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs() != null &&
                    Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().size() > 0) {

                String name = Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getTitle();
                String image = Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getImage();
                String description = Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getDescription();
                String upvote = Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getUpvoted() + "";
                String downvote = Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getDownvoted() + "";

                txvBlogUpvoteCount.setText(upvote);
                txvBlogDownvoteCount.setText(downvote);
                txvTitle.setText(name);
                if (image != null) {
                  /*  Picasso.get()
                            .load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + image))
                            .rotate(FileUtil.getCameraPhotoOrientation(AppConfig.getInstance().getBaseUrlImage() + image))
                            .placeholder(R.drawable.ic_user_placholder)
                            .into(imvBlog);*/
                    Glide.with(getActivity()).load(FileUtil.getRightAngleImage(AppConfig.getInstance().getBaseUrlImage() + image))
                            .placeholder(R.drawable.ic_user_placholder).into(imvUserImage);
                    imvBlog.setScaleType(ImageView.ScaleType.FIT_XY);
                    imvBlog.setRadius(15);
                }
//                txvDescription.setText(description);

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    txvDescription.setText(Html.fromHtml(description, Html.FROM_HTML_MODE_COMPACT));
                } else {
                    txvDescription.setText(Html.fromHtml(description));
                }

                if (Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getBlogVoting() != null &&
                        Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getBlogVoting().size() > 0) {

                    String type = Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getBlogVoting().get(0).getType();

                    if (type.equalsIgnoreCase("upvoted")) {
                        performUpvoting();
                    } else {
                        performDownVoting();
                    }
                }


                if (Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getBlogFavouriteUsers() != null &&
                        Blogs_WebHit_GET_viewAllBlogs.responseObject.getData().getBlogs().get(0).getBlogFavouriteUsers().size() > 0) {

                    imvBookmark.setImageResource(R.drawable.ic_bookmarked);
                    isBlogBookmarked = true;
                } else {
                    imvBookmark.setImageResource(R.drawable.ic_bookmark);
                    isBlogBookmarked = false;
                }

                requestAllComments();
            }
        }
    }

    public void requestAllComments() {
        Blogs_WebHit_GET_viewAllComments blogsWebHitGetViewAllComments = new Blogs_WebHit_GET_viewAllComments();
        blogsWebHitGetViewAllComments.getAllComments(new IWebCallback() {
            @Override
            public void onWebResult(boolean isSuccess, String strMsg) {
                showCommentsResults(isSuccess, strMsg);
            }

            @Override
            public void onWebException(Exception ex) {
                showCommentsResults(false, AppConfig.getInstance().getNetworkExceptionMessage(ex.toString()));
            }
        }, strBlogId);
    }

    private void showCommentsResults(boolean isSuccess, String strMsg) {
        if (isSuccess) {
            if (Blogs_WebHit_GET_viewAllComments.responseObject != null &&
                    Blogs_WebHit_GET_viewAllComments.responseObject.getData() != null &&
                    Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment() != null &&
                    Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().size() > 0) {

                if (listComments.size() > 0) {
                    listComments.clear();
                }
                if (listCommentsPanel.size() > 0) {
                    listCommentsPanel.clear();
                }

                for (int i = 0; i < Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().size(); i++) {

                    String id = Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().get(i).getId() + "";
                    String name = Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().get(i).getCommentedUsers().getFull_name() + "";
                    String comment = Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().get(i).getComment() + "";
                    String image = Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().get(i).getCommentedUsers().getImage() + "";
                    String upvoteCount = Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().get(i).getUpvoted() + "";
                    String time = Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().get(i).getCreated_at() + "";
                    boolean isUpvoted = false;
                    if (Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().get(i).getBlogCommentsVoting() != null &&
                            Blogs_WebHit_GET_viewAllComments.responseObject.getData().getBlogsComment().get(i).getBlogCommentsVoting().size() > 0) {

                        isUpvoted = true;
                    }


                    DModel_Comments dModelChatList = new DModel_Comments();
                    dModelChatList.setId(id);
                    dModelChatList.setName(name);
                    dModelChatList.setComment(comment);
                    dModelChatList.setTime(time);
                    dModelChatList.setUpvoteCount(upvoteCount);
                    dModelChatList.isUpvoted(isUpvoted);
                    dModelChatList.setImage(image);

                    listComments.add(dModelChatList);
                    listCommentsPanel.add(dModelChatList);
                }

                if (commentsRecyAdapter == null) {
                    commentsRecyAdapter = new CommentsRecyAdapter(new IAdapterCallback() {
                        @Override
                        public void onAdapterEventFired(int eventId, int position) {
                            switch (eventId) {
                                case IAdapterCallback.EVENT_A:
                                    if (listComments.get(position).isUpvoted) {
                                        requestDeleteCommentVoting(listComments.get(position).getId());
                                    } else {
                                        requestAddCommentVoting(listComments.get(position).getId());
                                    }
                                    break;

                                case IAdapterCallback.EVENT_B:

                                    new AlertDialog.Builder(requireContext())
                                            .setTitle("Confirmation")
                                            .setMessage("Are you sure you want to delete this comment?")

                                            // Specifying a listener allows you to take an action before dismissing the dialog.
                                            // The dialog is automatically dismissed when a dialog button is clicked.
                                            .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                                                public void onClick(DialogInterface dialog, int which) {
                                                    requestDeleteComment(listComments.get(position).getId());
                                                }
                                            })

                                            // A null listener allows the button to dismiss the dialog and take no further action.
                                            .setNegativeButton(android.R.string.cancel, null)
                                            .setIconAttribute(android.R.attr.alertDialogIcon)
                                            .show();
                                    break;
                                default:
                                    break;
                            }

                        }
                    }, getActivity(), listComments);

                    rcvChatList.setAdapter(commentsRecyAdapter);
                } else {
                    commentsRecyAdapter.notifyDataSetChanged();
                }


                if (adapter2 == null) {
                    adapter2 = new CommentsRecyAdapter(new IAdapterCallback() {
                        @Override
                        public void onAdapterEventFired(int eventId, int position) {
                            switch (eventId) {
                                case IAdapterCallback.EVENT_A:
                                    if (listComments.get(position).isUpvoted) {
                                        requestDeleteCommentVoting(listComments.get(position).getId());
                                    } else {
                                        requestAddCommentVoting(listComments.get(position).getId());
                                    }
                                    break;
                                default:
                                    break;
                            }

                        }
                    }, getActivity(), listCommentsPanel);

                    rcvChatListPanel.setAdapter(adapter2);
                } else {
                    adapter2.notifyDataSetChanged();
                }

            } else {
                Log.d("LOG_C", "showGetUsersResults: else called");
            }

        } else {
            CustomToast.

                    showToastMessage(getActivity(), strMsg, Toast.LENGTH_SHORT);
        }
    }


    private void navToUserProfileFragment(String _id, boolean isMyProfile) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new UserProfileFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_user_id", _id);
        bundle.putBoolean("key_is_my_profile", isMyProfile);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserProfileFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserProfileFragment);
        ft.hide(this);
        ft.commit();
    }

    private void navToChatFragment(String _id, String _name, String _image) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.setCustomAnimations(R.anim.enter_from_right, R.anim.exit_to_left,
                R.anim.enter_from_left, R.anim.exit_to_right);
        Fragment frgSignIn = new ChatFragment();
        Bundle bundle = new Bundle();
        Log.d("LOG_SOCKET", "receiver id : " + _id);
        bundle.putString("key_user_id", _id);
        bundle.putString("key_user_name", _name);
        bundle.putString("key_user_image", _image);
        frgSignIn.setArguments(bundle);
        ft.add(R.id.act_main_content_frg, frgSignIn, AppConstt.FragTag.FN_UserChatFragment);
        ft.addToBackStack(AppConstt.FragTag.FN_UserChatFragment);
        ft.hide(this);
        ft.commit();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!isHidden()) {
            iBadgeUpdateListener = (IBadgeUpdateListener) getActivity();

            iBadgeUpdateListener.setBottomTabVisiblity(View.VISIBLE);
            requestGetUsers(strBlogId);
        }
    }
}
