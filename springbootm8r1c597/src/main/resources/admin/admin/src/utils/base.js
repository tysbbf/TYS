const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootm8r1c597/",
            name: "springbootm8r1c597",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootm8r1c597/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于springboot的文物管理系统的设计与实现"
        } 
    }
}
export default base
