//package com.darcy.ai.compose.page
//
//import androidx.compose.foundation.BorderStroke
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyRow
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.Icon
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.OutlinedButton
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Surface
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.darcy.ai.compose.R
//
///**
// * 首页组件 - 电商应用主页面
// * 设计尺寸: 375px x 812px (iPhone X)
// */
//@Composable
//fun HomeScreen(
//    modifier: Modifier = Modifier
//) {
//    Scaffold(
//        modifier = modifier.fillMaxSize(),
//        bottomBar = { BottomNavigationBar() },
//        containerColor = Color.White
//    ) { paddingValues ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues)
//                .verticalScroll(rememberScrollState())
//        ) {
//            // 状态栏区域（44px）
//            StatusBar()
//
//            // 搜索栏（40px）top: 52px
//            SearchBar()
//
//            // 标签栏（32px）top: 100px
//            TagsSection()
//
//            // 轮播图（136px）top: 140px
//            BannerSection()
//
//            // 分类检索（158px）top: 284px
//            CategorySection()
//
//            // 商品列表（277px）top: 457px
//            ProductSection()
//
//            // Title 区域（150px）top: 767px
//            TitleSection()
//
//            // 底部留白
//            Spacer(modifier = Modifier.height(80.dp))
//        }
//    }
//}
//
///**
// * 状态栏占位 - 高度 44px
// */
//@Composable
//private fun StatusBar() {
//    Box(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(44.dp)
//            .background(Color.White)
//    ) {
//        // 时间显示（左侧）
//        Box(
//            modifier = Modifier
//                .padding(start = 21.dp, top = 12.dp)
//        ) {
//            Icon(
//                painter = painterResource(id = R.drawable.ic_time),
//                contentDescription = null,
//                modifier = Modifier.size(54.dp, 21.dp),
//                tint = Color.Unspecified
//            )
//        }
//
//        // 状态图标（右侧）
//        Row(
//            modifier = Modifier
//                .align(Alignment.CenterEnd)
//                .padding(end = 16.dp),
//            horizontalArrangement = Arrangement.spacedBy(6.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Icon(
//                painter = painterResource(id = R.drawable.ic_signal),
//                contentDescription = null,
//                modifier = Modifier.size(18.dp),
//                tint = Color.Unspecified
//            )
//            Icon(
//                painter = painterResource(id = R.drawable.ic_wifi),
//                contentDescription = null,
//                modifier = Modifier.size(18.dp),
//                tint = Color.Unspecified
//            )
//            Icon(
//                painter = painterResource(id = R.drawable.ic_battery),
//                contentDescription = null,
//                modifier = Modifier.size(25.dp, 11.dp),
//                tint = Color.Unspecified
//            )
//        }
//    }
//}
//
///**
// * 搜索栏 - 高度 40px, 圆角 8px, 背景 #F5F5F5
// */
//@Composable
//private fun SearchBar() {
//    Box(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp)
//            .height(40.dp)
//            .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
//            .padding(horizontal = 12.dp),
//        contentAlignment = Alignment.CenterStart
//    ) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Icon(
//                painter = painterResource(id = R.drawable.ic_search),
//                contentDescription = "搜索",
//                modifier = Modifier.size(24.dp),
//                tint = Color.Unspecified
//            )
//            Spacer(modifier = Modifier.width(12.dp))
//            Text(
//                text = "输入搜索",
//                fontSize = 16.sp,
//                fontWeight = FontWeight.Normal,
//                color = Color(0xFF828282)
//            )
//        }
//    }
//}
//
///**
// * 标签栏 - 高度 32px, 间距 8px
// */
//@Composable
//private fun TagsSection() {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp),
//        horizontalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        // 喜欢 - 宽度 70px
//        TagButton(
//            iconRes = R.drawable.ic_like,
//            text = "喜欢",
//            width = 70.dp
//        )
//        // 历史记录 - 宽度 98px
//        TagButton(
//            iconRes = R.drawable.ic_history,
//            text = "历史记录",
//            width = 98.dp
//        )
//        // 关注 - 宽度 70px
//        TagButton(
//            iconRes = R.drawable.ic_follow,
//            text = "关注",
//            width = 70.dp
//        )
//        // 订单 - 宽度 70px
//        TagButton(
//            iconRes = R.drawable.ic_order,
//            text = "订单",
//            width = 70.dp
//        )
//    }
//}
//
///**
// * 单个标签按钮 - 高度 32px, 圆角 6px, 边框 #E6E6E6
// */
//@Composable
//private fun TagButton(
//    iconRes: Int,
//    text: String,
//    width: androidx.compose.ui.unit.Dp,
//    onClick: () -> Unit = {}
//) {
//    OutlinedButton(
//        onClick = onClick,
//        modifier = Modifier
//            .width(width)
//            .height(32.dp),
//        shape = RoundedCornerShape(6.dp),
//        border = BorderStroke(1.dp, Color(0xFFE6E6E6)),
//        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 5.dp)
//    ) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.spacedBy(6.dp)
//        ) {
//            Icon(
//                painter = painterResource(id = iconRes),
//                contentDescription = null,
//                modifier = Modifier.size(16.dp),
//                tint = Color.Unspecified
//            )
//            Text(
//                text = text,
//                fontSize = 14.sp,
//                fontWeight = FontWeight.Medium,
//                color = Color(0xFF1A1A1A)
//            )
//        }
//    }
//}
//
///**
// * 轮播图区域 - 高度 136px, 圆角 8px
// */
//@Composable
//private fun BannerSection() {
//    Box(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp)
//            .height(136.dp)
//            .clip(RoundedCornerShape(8.dp))
//    ) {
//        Image(
//            painter = painterResource(id = R.drawable.img_banner),
//            contentDescription = "轮播图",
//            modifier = Modifier.fillMaxSize(),
//            contentScale = ContentScale.Crop
//        )
//        // 轮播图标题 - 位置: left 20px, top 54px
//        Text(
//            text = "轮播图",
//            modifier = Modifier
//                .padding(start = 20.dp, top = 54.dp),
//            fontSize = 20.sp,
//            fontWeight = FontWeight.SemiBold,
//            color = Color.Black
//        )
//        // 指示器 - 位置: bottom 8px, center
//        Icon(
//            painter = painterResource(id = R.drawable.ic_indicator),
//            contentDescription = null,
//            modifier = Modifier
//                .align(Alignment.BottomCenter)
//                .padding(bottom = 8.dp),
//            tint = Color.Unspecified
//        )
//    }
//}
//
///**
// * 分类检索区域 - 高度 158px
// */
//@Composable
//private fun CategorySection() {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(top = 16.dp)
//    ) {
//        // 标题 - 高度 38px
//        SectionTitle(
//            title = "分类检索",
//            iconRes = R.drawable.ic_category_arrow
//        )
//
//        // 分类列表 - 高度 120px
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 16.dp, vertical = 8.dp),
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            CategoryItem(
//                imageRes = R.drawable.img_category1,
//                name = "分类1"
//            )
//            CategoryItem(
//                imageRes = R.drawable.img_category2,
//                name = "分类2"
//            )
//            CategoryItem(
//                imageRes = R.drawable.img_category3,
//                name = "分类3"
//            )
//            CategoryItem(
//                imageRes = R.drawable.img_category4,
//                name = "分类4"
//            )
//        }
//    }
//}
//
///**
// * 分类项 - 宽度 76px, 高度 104px
// * 图片: 76x76px, 圆角 38px (圆形)
// */
//@Composable
//private fun CategoryItem(
//    imageRes: Int,
//    name: String
//) {
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier.width(76.dp)
//    ) {
//        Image(
//            painter = painterResource(id = imageRes),
//            contentDescription = name,
//            modifier = Modifier
//                .size(76.dp)
//                .clip(CircleShape)
//                .background(Color(0xFFF7F7F7)),
//            contentScale = ContentScale.Crop
//        )
//        Spacer(modifier = Modifier.height(8.dp))
//        Text(
//            text = name,
//            fontSize = 14.sp,
//            fontWeight = FontWeight.Medium,
//            color = Color(0xFF161823),
//            letterSpacing = 0.14.sp
//        )
//    }
//}
//
///**
// * 商品列表区域 - 高度 277px
// */
//@Composable
//private fun ProductSection() {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(top = 16.dp)
//    ) {
//        // 标题 - 高度 38px
//        SectionTitle(
//            title = "商品",
//            iconRes = R.drawable.ic_product_arrow
//        )
//
//        // 商品横向滚动列表 - 高度 239px
//        LazyRow(
//            modifier = Modifier.fillMaxWidth(),
//            contentPadding = PaddingValues(horizontal = 16.dp),
//            horizontalArrangement = Arrangement.spacedBy(16.dp)
//        ) {
//            items(productList) { product ->
//                ProductCard(product = product)
//            }
//        }
//    }
//}
//
///**
// * 商品卡片 - 宽度 148px, 高度 223px
// * 图片: 148x148px, 圆角 8px
// */
//@Composable
//private fun ProductCard(product: Product) {
//    Column(
//        modifier = Modifier.width(148.dp)
//    ) {
//        Image(
//            painter = painterResource(id = product.imageRes),
//            contentDescription = product.name,
//            modifier = Modifier
//                .size(148.dp)
//                .clip(RoundedCornerShape(8.dp))
//                .background(Color(0xFFF7F7F7)),
//            contentScale = ContentScale.Crop
//        )
//        Spacer(modifier = Modifier.height(12.dp))
//        // 品牌 - 12px, 颜色 rgba(0,0,0,0.5)
//        Text(
//            text = product.brand,
//            fontSize = 12.sp,
//            fontWeight = FontWeight.Normal,
//            color = Color(0x80000000)
//        )
//        Spacer(modifier = Modifier.height(4.dp))
//        // 产品名称 - 14px
//        Text(
//            text = product.name,
//            fontSize = 14.sp,
//            fontWeight = FontWeight.Normal,
//            color = Color.Black
//        )
//        Spacer(modifier = Modifier.height(4.dp))
//        // 价格 - 16px, Medium
//        Text(
//            text = "￥${product.price}",
//            fontSize = 16.sp,
//            fontWeight = FontWeight.Medium,
//            color = Color.Black
//        )
//    }
//}
//
///**
// * Title 区域（图片列表）- 高度 150px
// */
//@Composable
//private fun TitleSection() {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(top = 16.dp)
//    ) {
//        // 标题 - 高度 38px
//        SectionTitle(
//            title = "Title",
//            iconRes = R.drawable.ic_title_arrow
//        )
//
//        // 图片横向列表 - 高度 112px
//        LazyRow(
//            modifier = Modifier.fillMaxWidth(),
//            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
//            horizontalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            items(titleImageList) { imageRes ->
//                Image(
//                    painter = painterResource(id = imageRes),
//                    contentDescription = null,
//                    modifier = Modifier
//                        .size(96.dp)
//                        .clip(RoundedCornerShape(8.dp))
//                        .background(Color(0xFFF7F7F7)),
//                    contentScale = ContentScale.Crop
//                )
//            }
//        }
//    }
//}
//
///**
// * 区域标题组件 - 高度 38px
// */
//@Composable
//private fun SectionTitle(
//    title: String,
//    iconRes: Int
//) {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp)
//            .height(38.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Text(
//            text = title,
//            fontSize = 16.sp,
//            fontWeight = FontWeight.SemiBold,
//            color = Color.Black
//        )
//        Spacer(modifier = Modifier.width(4.dp))
//        // 箭头图标组合
//        Box(
//            modifier = Modifier.size(20.dp)
//        ) {
//            Icon(
//                painter = painterResource(id = R.drawable.ic_arrow_bg),
//                contentDescription = null,
//                modifier = Modifier.fillMaxSize(),
//                tint = Color.Unspecified
//            )
//            Icon(
//                painter = painterResource(id = iconRes),
//                contentDescription = null,
//                modifier = Modifier
//                    .padding(start = 7.dp, top = 3.dp)
//                    .size(6.dp, 10.dp),
//                tint = Color.Unspecified
//            )
//        }
//    }
//}
//
///**
// * 底部导航栏 - 高度 78px
// * 阴影: 0px -0.5px 0px rgba(0,0,0,0.10)
// */
//@Composable
//private fun BottomNavigationBar() {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .background(Color.White)
//    ) {
//        // 导航图标区域 - 高度 44px
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(44.dp),
//            horizontalArrangement = Arrangement.SpaceEvenly,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            NavItem(iconRes = R.drawable.ic_nav_home)
//            NavItem(iconRes = R.drawable.ic_nav_category)
//            NavItem(iconRes = R.drawable.ic_nav_cart)
//            NavItem(iconRes = R.drawable.ic_nav_message)
//            NavItem(iconRes = R.drawable.ic_nav_profile)
//        }
//        // Home Indicator - 高度 34px
//        Box(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(34.dp)
//        ) {
//            Box(
//                modifier = Modifier
//                    .width(134.dp)
//                    .height(5.dp)
//                    .align(Alignment.Center)
//                    .background(Color.Black, RoundedCornerShape(100.dp))
//            )
//        }
//    }
//}
//
///**
// * 导航项 - 宽度 76px, 高度 44px
// */
//@Composable
//private fun NavItem(iconRes: Int) {
//    Box(
//        modifier = Modifier.size(76.dp, 44.dp),
//        contentAlignment = Alignment.Center
//    ) {
//        Icon(
//            painter = painterResource(id = iconRes),
//            contentDescription = null,
//            modifier = Modifier.size(24.dp),
//            tint = Color.Unspecified
//        )
//    }
//}
//
//// ==================== 数据模型 ====================
//
//data class Product(
//    val id: Int,
//    val imageRes: Int,
//    val brand: String,
//    val name: String,
//    val price: String
//)
//
//// 商品数据
//private val productList = listOf(
//    Product(1, R.drawable.img_product1, "品牌", "产品名称", "10.99"),
//    Product(2, R.drawable.img_product2, "品牌", "产品名称", "10.99"),
//    Product(3, R.drawable.img_product3, "品牌", "产品名称 name", "10.99")
//)
//
//// Title 区域图片
//private val titleImageList = listOf(
//    R.drawable.img_title1,
//    R.drawable.img_title2,
//    R.drawable.img_title3,
//    R.drawable.img_title4
//)
//
//// ==================== 预览 ====================
//
//@Preview(
//    showBackground = true,
//    device = "id:pixel_5",
//    showSystemUi = true
//)
//@Composable
//fun Home2ScreenPreview() {
//    MaterialTheme {
//        Surface {
//            HomeScreen()
//        }
//    }
//}
