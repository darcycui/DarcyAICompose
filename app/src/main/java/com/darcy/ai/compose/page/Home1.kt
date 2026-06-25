//package com.darcy.ai.compose.page
//
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.border
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.TextStyle
//import androidx.compose.ui.text.font.FontFamily
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.text.style.TextOverflow
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import coil3.compose.rememberAsyncImagePainter
//
////import coil.compose.rememberAsyncImagePainter
//
//// 颜色定义
//val primaryTextColor = Color(0xFF161823)
//val secondaryTextColor = Color(0xFF828282)
//val backgroundColor = Color.White
//val secondaryBackgroundColor = Color(0xFFF5F5F5)
//val borderColor = Color(0xFFE6E6E6)
//val placeholderColor = Color(0xFF828282)
//
//// 字体样式
//val titleStyle = TextStyle(
//    fontFamily = FontFamily.SansSerif,
//    fontWeight = FontWeight.SemiBold,
//    fontSize = 16.sp,
//    letterSpacing = (-0.32).sp
//)
//
//val bodyStyle = TextStyle(
//    fontFamily = FontFamily.SansSerif,
//    fontWeight = FontWeight.Normal,
//    fontSize = 14.sp
//)
//
//val mediumStyle = TextStyle(
//    fontFamily = FontFamily.SansSerif,
//    fontWeight = FontWeight.Medium,
//    fontSize = 14.sp
//)
//
//val priceStyle = TextStyle(
//    fontFamily = FontFamily.SansSerif,
//    fontWeight = FontWeight.Medium,
//    fontSize = 16.sp
//)
//
//@Composable
//fun HomeScreen() {
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(backgroundColor)
//    ) {
//        Column(
//            modifier = Modifier.fillMaxSize()
//        ) {
//            // Status Bar
//            StatusBar()
//
//            // Search Bar
//            SearchBar()
//
//            // Pills
//            PillsRow()
//
//            // Banner
//            Banner()
//
//            // Category Section
//            CategorySection()
//
//            // Products Section
//            ProductsSection()
//
//            // Another Section
//            AnotherSection()
//        }
//
//        // Tab Bar
//        TabBar(modifier = Modifier.align(Alignment.BottomCenter))
//    }
//}
//
//@Composable
//fun StatusBar() {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(44.dp)
//            .padding(horizontal = 16.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        // Time (placeholder)
//        Text(
//            text = "9:41",
//            style = bodyStyle,
//            color = primaryTextColor
//        )
//        Spacer(modifier = Modifier.weight(1f))
//        // Right side icons (placeholder)
//        // Add battery, signal, wifi icons here
//    }
//}
//
//@Composable
//fun SearchBar() {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp)
//            .height(40.dp)
//            .background(secondaryBackgroundColor, RoundedCornerShape(8.dp))
//            .padding(horizontal = 12.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        // Search icon
//        Image(
//            painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/f8a5d9d3-6484-4edd-b2c1-3a44379f6f79"),
//            contentDescription = "Search",
//            modifier = Modifier.size(24.dp)
//        )
//        Spacer(modifier = Modifier.width(8.dp))
//        Text(
//            text = "输入搜索",
//            style = bodyStyle,
//            color = placeholderColor,
//            modifier = Modifier.weight(1f)
//        )
//    }
//}
//
//@Composable
//fun PillsRow() {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp),
//        horizontalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        PillItem(
//            iconUrl = "https://www.figma.com/api/mcp/asset/11f7ffc8-58ba-4a42-925c-2d1a028b5660",
//            text = "喜欢"
//        )
//        PillItem(
//            iconUrl = "https://www.figma.com/api/mcp/asset/0cac3bf7-4d78-4d4a-9297-ef4cddf82b92",
//            text = "历史记录"
//        )
//        PillItem(
//            iconUrl = "https://www.figma.com/api/mcp/asset/f39c14b2-1a5e-45d0-a428-ca82e02861d1",
//            text = "关注"
//        )
//        PillItem(
//            iconUrl = "https://www.figma.com/api/mcp/asset/17a2b16d-a4b6-4b4e-8f13-0a6229cb0cf2",
//            text = "订单"
//        )
//    }
//}
//
//@Composable
//fun PillItem(iconUrl: String, text: String) {
//    Row(
//        modifier = Modifier
//            .border(1.dp, borderColor, RoundedCornerShape(6.dp))
//            .padding(horizontal = 10.dp, vertical = 5.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Image(
//            painter = rememberAsyncImagePainter(iconUrl),
//            contentDescription = null,
//            modifier = Modifier.size(18.dp)
//        )
//        Spacer(modifier = Modifier.width(4.dp))
//        Text(
//            text = text,
//            style = mediumStyle,
//            color = primaryTextColor
//        )
//    }
//}
//
//@Composable
//fun Banner() {
//    Box(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp)
//            .height(136.dp)
//            .clip(RoundedCornerShape(8.dp))
//    ) {
//        Image(
//            painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/2a8c1c3f-49c6-4312-b251-f704fd6513f4"),
//            contentDescription = "Banner",
//            modifier = Modifier.fillMaxSize(),
//            contentScale = ContentScale.Crop
//        )
//        Text(
//            text = "轮播图",
//            style = TextStyle(
//                fontFamily = FontFamily.SansSerif,
//                fontWeight = FontWeight.SemiBold,
//                fontSize = 20.sp,
//                letterSpacing = (-0.4).sp
//            ),
//            color = Color.Black,
//            modifier = Modifier
//                .align(Alignment.CenterStart)
//                .padding(start = 20.dp)
//        )
//        // Pagination indicator
//        Box(
//            modifier = Modifier
//                .align(Alignment.BottomCenter)
//                .padding(bottom = 8.dp)
//                .width(45.dp)
//                .height(5.dp)
//                .background(Color.Black, RoundedCornerShape(50))
//        )
//    }
//}
//
//@Composable
//fun CategorySection() {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp)
//    ) {
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                text = "分类检索",
//                style = titleStyle,
//                color = Color.Black
//            )
//            Spacer(modifier = Modifier.weight(1f))
//            // Chevron right
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/dcc83d27-0039-4599-b6b5-2c4a91f5b7af"),
//                contentDescription = "Chevron",
//                modifier = Modifier.size(14.dp, 7.dp)
//            )
//        }
//        Spacer(modifier = Modifier.height(8.dp))
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.spacedBy(24.dp)
//        ) {
//            CategoryItem(
//                "https://www.figma.com/api/mcp/asset/8a3972af-4719-40fe-b63d-1468134e387d",
//                "分类1"
//            )
//            CategoryItem(
//                "https://www.figma.com/api/mcp/asset/30ec7e44-4557-4abf-884c-eb17e6c38eb4",
//                "分类2"
//            )
//            CategoryItem(
//                "https://www.figma.com/api/mcp/asset/cec24710-4132-4ba5-8ed2-ef15abba4a47",
//                "分类3"
//            )
//            CategoryItem(
//                "https://www.figma.com/api/mcp/asset/ad175ca6-ad9c-4905-829c-1d533854e9bf",
//                "分类4"
//            )
//        }
//    }
//}
//
//@Composable
//fun CategoryItem(imageUrl: String, text: String) {
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        Image(
//            painter = rememberAsyncImagePainter(imageUrl),
//            contentDescription = null,
//            modifier = Modifier
//                .size(76.dp)
//                .clip(CircleShape)
//                .background(Color(0xFFF7F7F7)),
//            contentScale = ContentScale.Crop
//        )
//        Text(
//            text = text,
//            style = mediumStyle,
//            color = primaryTextColor,
//            textAlign = TextAlign.Center,
//            modifier = Modifier.width(76.dp)
//        )
//    }
//}
//
//@Composable
//fun ProductsSection() {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp)
//    ) {
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                text = "商品",
//                style = titleStyle,
//                color = Color.Black
//            )
//            Spacer(modifier = Modifier.weight(1f))
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/dcc83d27-0039-4599-b6b5-2c4a91f5b7af"),
//                contentDescription = "Chevron",
//                modifier = Modifier.size(14.dp, 7.dp)
//            )
//        }
//        Spacer(modifier = Modifier.height(8.dp))
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            ProductCard(
//                "https://www.figma.com/api/mcp/asset/f35a1a97-1667-46db-ac08-199381655900",
//                "品牌",
//                "产品名称",
//                "￥10.99"
//            )
//            ProductCard(
//                "https://www.figma.com/api/mcp/asset/cf507025-9fe3-4ad8-af5e-0cb5ce17969f",
//                "品牌",
//                "产品名称",
//                "￥10.99"
//            )
//            ProductCard(
//                "https://www.figma.com/api/mcp/asset/52948bfd-f1f2-4b4d-89c6-68b5492af83c",
//                "品牌",
//                "产品名称 name",
//                "￥10.99"
//            )
//        }
//    }
//}
//
//@Composable
//fun ProductCard(imageUrl: String, brand: String, name: String, price: String) {
//    Column(
//        modifier = Modifier.width(148.dp),
//        verticalArrangement = Arrangement.spacedBy(12.dp)
//    ) {
//        Image(
//            painter = rememberAsyncImagePainter(imageUrl),
//            contentDescription = null,
//            modifier = Modifier
//                .size(148.dp)
//                .clip(RoundedCornerShape(8.dp))
//                .background(Color(0xFFF7F7F7)),
//            contentScale = ContentScale.Crop
//        )
//        Column(
//            verticalArrangement = Arrangement.spacedBy(2.dp)
//        ) {
//            Text(
//                text = brand,
//                style = bodyStyle.copy(fontSize = 12.sp),
//                color = secondaryTextColor,
//                maxLines = 1,
//                overflow = TextOverflow.Ellipsis
//            )
//            Text(
//                text = name,
//                style = bodyStyle,
//                color = Color.Black,
//                maxLines = 1,
//                overflow = TextOverflow.Ellipsis
//            )
//            Text(
//                text = price,
//                style = priceStyle,
//                color = Color.Black,
//                maxLines = 1,
//                overflow = TextOverflow.Ellipsis
//            )
//        }
//    }
//}
//
//@Composable
//fun AnotherSection() {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp)
//    ) {
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text(
//                text = "Title",
//                style = titleStyle,
//                color = Color.Black
//            )
//            Spacer(modifier = Modifier.weight(1f))
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/dcc83d27-0039-4599-b6b5-2c4a91f5b7af"),
//                contentDescription = "Chevron",
//                modifier = Modifier.size(14.dp, 7.dp)
//            )
//        }
//        Spacer(modifier = Modifier.height(8.dp))
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/13856409-ee40-4e24-9d29-382a4a9d1dd2"),
//                contentDescription = null,
//                modifier = Modifier
//                    .size(96.dp)
//                    .clip(RoundedCornerShape(8.dp))
//                    .background(Color(0xFFF7F7F7)),
//                contentScale = ContentScale.Crop
//            )
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/c6765c63-abc2-44d5-bbb4-cca5dc070436"),
//                contentDescription = null,
//                modifier = Modifier
//                    .size(96.dp)
//                    .clip(RoundedCornerShape(8.dp))
//                    .background(Color(0xFFF7F7F7)),
//                contentScale = ContentScale.Crop
//            )
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/89a50d5d-fdc3-4ca3-8169-ed5ed95b8687"),
//                contentDescription = null,
//                modifier = Modifier
//                    .size(96.dp)
//                    .clip(RoundedCornerShape(8.dp))
//                    .background(Color(0xFFF7F7F7)),
//                contentScale = ContentScale.Crop
//            )
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/e7381fc6-def4-4471-8285-a809fae8b5eb"),
//                contentDescription = null,
//                modifier = Modifier
//                    .size(96.dp)
//                    .clip(RoundedCornerShape(8.dp)),
//                contentScale = ContentScale.Crop
//            )
//        }
//    }
//}
//
//@Composable
//fun TabBar(modifier: Modifier = Modifier) {
//    Box(
//        modifier = modifier
//            .fillMaxWidth()
//            .height(78.dp)
//            .background(Color.White.copy(alpha = 0.9f)) // Backdrop blur approximation
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(44.dp)
//                .align(Alignment.TopCenter),
//            horizontalArrangement = Arrangement.SpaceEvenly,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/ff0a0e2e-f713-4c9b-bcd6-77b829e9fda3"),
//                contentDescription = "Home",
//                modifier = Modifier.size(24.dp)
//            )
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/de14f777-6baf-48bc-88cb-49bf5b695cc9"),
//                contentDescription = "Discover",
//                modifier = Modifier.size(24.dp)
//            )
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/879ad56d-1468-4dca-9bf0-d24632833a4d"),
//                contentDescription = "Cart",
//                modifier = Modifier.size(24.dp)
//            )
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/2ccd470a-0520-4648-85e1-8fb276f89931"),
//                contentDescription = "Bell",
//                modifier = Modifier.size(24.dp)
//            )
//            Image(
//                painter = rememberAsyncImagePainter("https://www.figma.com/api/mcp/asset/e6f8a811-e456-4c1f-b55e-94a898d91778"),
//                contentDescription = "Person",
//                modifier = Modifier.size(24.dp)
//            )
//        }
//        // Home Indicator
//        Box(
//            modifier = Modifier
//                .align(Alignment.BottomCenter)
//                .padding(bottom = 8.dp)
//                .width(134.dp)
//                .height(5.dp)
//                .background(Color.Black, RoundedCornerShape(50))
//        )
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun HomeScreenPreview() {
//    HomeScreen()
//}