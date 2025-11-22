-- 1. 创建数据库
CREATE DATABASE IF NOT EXISTS mall_demo
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE mall_demo;

-- 2. 用户表：t_user
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码（加密后）',
    phone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    email VARCHAR(50) DEFAULT NULL COMMENT '邮箱',
    role TINYINT NOT NULL DEFAULT 0 COMMENT '角色：0-普通用户 1-商家 2-管理员',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_username (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='用户表';

-- 3. 分类表：t_category（可选）
DROP TABLE IF EXISTS t_category;
CREATE TABLE t_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    name VARCHAR(50) NOT NULL COMMENT '分类名称',
    parent_id BIGINT DEFAULT 0 COMMENT '父分类ID，0表示一级分类',
    sort INT DEFAULT 0 COMMENT '排序值，越大越靠前',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_parent_id (parent_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='商品分类表';

-- 4. 商品表：t_product
DROP TABLE IF EXISTS t_product;
CREATE TABLE t_product (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    name VARCHAR(100) NOT NULL COMMENT '商品名称',
    sub_title VARCHAR(255) DEFAULT NULL COMMENT '副标题/简短描述',
    description TEXT DEFAULT NULL COMMENT '商品详细描述',
    main_image VARCHAR(255) DEFAULT NULL COMMENT '主图URL',
    price DECIMAL(10,2) NOT NULL COMMENT '原价',
    stock INT NOT NULL DEFAULT 0 COMMENT '库存数量',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-下架 1-上架',
    category_id BIGINT DEFAULT NULL COMMENT '分类ID',
    merchant_id BIGINT NOT NULL COMMENT '商家用户ID',
    is_new TINYINT NOT NULL DEFAULT 0 COMMENT '是否新品：0-否 1-是',
    discount_price DECIMAL(10,2) DEFAULT NULL COMMENT '优惠价（限时优惠用）',
    discount_start DATETIME DEFAULT NULL COMMENT '优惠开始时间',
    discount_end DATETIME DEFAULT NULL COMMENT '优惠结束时间',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_category (category_id),
    INDEX idx_merchant (merchant_id),
    INDEX idx_status (status),
    INDEX idx_is_new (is_new),
    CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES t_category(id),
    CONSTRAINT fk_product_merchant FOREIGN KEY (merchant_id) REFERENCES t_user(id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='商品表';

-- 5. 购物车表：t_cart_item
DROP TABLE IF EXISTS t_cart_item;
CREATE TABLE t_cart_item (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    quantity INT NOT NULL DEFAULT 1 COMMENT '商品数量',
    selected TINYINT NOT NULL DEFAULT 1 COMMENT '是否选中：1-选中 0-未选中',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_user_product (user_id, product_id),
    INDEX idx_user (user_id),
    INDEX idx_product (product_id),
    CONSTRAINT fk_cart_user FOREIGN KEY (user_id) REFERENCES t_user(id),
    CONSTRAINT fk_cart_product FOREIGN KEY (product_id) REFERENCES t_product(id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='购物车明细表';

-- 6. 订单主表：t_order
DROP TABLE IF EXISTS t_order;
CREATE TABLE t_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    order_no VARCHAR(64) NOT NULL COMMENT '订单号',
    user_id BIGINT NOT NULL COMMENT '下单用户ID',
    total_amount DECIMAL(10,2) NOT NULL COMMENT '订单总金额（原价合计）',
    pay_amount DECIMAL(10,2) NOT NULL COMMENT '实际支付金额（含优惠）',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '订单状态：1-已支付(模拟) 2-已取消 3-已完成',
    pay_time DATETIME DEFAULT NULL COMMENT '支付时间（模拟支付时写当前时间）',
    receiver_name VARCHAR(50) NOT NULL COMMENT '收货人姓名',
    receiver_phone VARCHAR(20) NOT NULL COMMENT '收货人电话',
    receiver_address VARCHAR(255) NOT NULL COMMENT '收货地址',
    remark VARCHAR(255) DEFAULT NULL COMMENT '订单备注',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否 1-是（用户删除记录）',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_order_no (order_no),
    INDEX idx_user (user_id),
    INDEX idx_status (status),
    CONSTRAINT fk_order_user FOREIGN KEY (user_id) REFERENCES t_user(id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='订单主表';

-- 7. 订单明细表：t_order_item
DROP TABLE IF EXISTS t_order_item;
CREATE TABLE t_order_item (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    product_name VARCHAR(100) NOT NULL COMMENT '商品名称（冗余）',
    product_price DECIMAL(10,2) NOT NULL COMMENT '商品当时单价（冗余）',
    quantity INT NOT NULL COMMENT '购买数量',
    total_price DECIMAL(10,2) NOT NULL COMMENT '小计金额',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_order (order_id),
    INDEX idx_product (product_id),
    CONSTRAINT fk_order_item_order FOREIGN KEY (order_id) REFERENCES t_order(id),
    CONSTRAINT fk_order_item_product FOREIGN KEY (product_id) REFERENCES t_product(id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='订单明细表';

-- 8. 商品评论表：t_product_comment（选做）
DROP TABLE IF EXISTS t_product_comment;
CREATE TABLE t_product_comment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    order_id BIGINT NOT NULL COMMENT '订单ID（保证已购买用户评价）',
    rating TINYINT NOT NULL DEFAULT 5 COMMENT '评分：1-5星',
    content VARCHAR(500) DEFAULT NULL COMMENT '评论内容',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_product (product_id),
    INDEX idx_user (user_id),
    INDEX idx_order (order_id),
    CONSTRAINT fk_comment_product FOREIGN KEY (product_id) REFERENCES t_product(id),
    CONSTRAINT fk_comment_user FOREIGN KEY (user_id) REFERENCES t_user(id),
    CONSTRAINT fk_comment_order FOREIGN KEY (order_id) REFERENCES t_order(id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='商品评论表';

-- 9. 积分账户表：t_point_account（选做）
DROP TABLE IF EXISTS t_point_account;
CREATE TABLE t_point_account (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL UNIQUE COMMENT '用户ID',
    total_points INT NOT NULL DEFAULT 0 COMMENT '当前可用积分',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_point_account_user FOREIGN KEY (user_id) REFERENCES t_user(id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='积分账户表';

-- 10. 积分流水表：t_point_history（选做）
DROP TABLE IF EXISTS t_point_history;
CREATE TABLE t_point_history (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    order_id BIGINT DEFAULT NULL COMMENT '关联订单ID（获得/使用积分关联的订单）',
    change_points INT NOT NULL COMMENT '积分变化数量（正数增加，负数减少）',
    type TINYINT NOT NULL COMMENT '类型：1-获得 2-消费',
    remark VARCHAR(100) DEFAULT NULL COMMENT '备注',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user (user_id),
    INDEX idx_order (order_id),
    CONSTRAINT fk_point_history_user FOREIGN KEY (user_id) REFERENCES t_user(id),
    CONSTRAINT fk_point_history_order FOREIGN KEY (order_id) REFERENCES t_order(id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT='积分流水表';
